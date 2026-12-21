package moddedmite.rustedironcore.mixin.util;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import moddedmite.rustedironcore.api.event.Handlers;
import moddedmite.rustedironcore.api.event.events.CraftingRecipeRegisterEvent;
import moddedmite.rustedironcore.api.util.Platform;
import moddedmite.rustedironcore.internal.Bootstrap;
import moddedmite.rustedironcore.internal.event.BootstrapEvents;
import moddedmite.rustedironcore.internal.event.BootstrapRecipes;
import moddedmite.rustedironcore.internal.event.Hooks;
import moddedmite.rustedironcore.internal.unsafe.CraftingResultAccess;
import net.minecraft.*;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import java.util.Comparator;
import java.util.List;

@Mixin(CraftingManager.class)
public abstract class CraftingManagerMixin {
    @WrapOperation(method = "<init>", at = @At(value = "FIELD", target = "Lnet/minecraft/CraftingManager;recipes:Ljava/util/List;", opcode = Opcodes.PUTFIELD))
    private void beginRegistration(CraftingManager manager, List<?> recipes, Operation<Void> original) {
        original.call(manager, recipes);
        BootstrapEvents.enter(manager);
    }

    @WrapOperation(method = "<init>", at = @At(value = "INVOKE", target = "Ljava/util/Collections;sort(Ljava/util/List;Ljava/util/Comparator;)V"))
    private void postRecipes(List<IRecipe> list, Comparator<? super IRecipe> c, Operation<Void> original) {
        CraftingRecipeRegisterEvent event = new CraftingRecipeRegisterEvent(list);
        BootstrapRecipes.trackRemovals(list, () -> Handlers.Crafting.publish(event));
        BootstrapRecipes.addRicRecipes((CraftingManager) (Object) this, event);
        original.call(list, c);
    }

    @Inject(method = "<init>", at = @At("RETURN"))
    private void onInit(CallbackInfo ci) {
        Hooks.postCraftingRecipeRegister();
        Bootstrap.logStage("crafting recipe");
    }

    @Inject(method = "findMatchingRecipe", at = @At(value = "INVOKE", target = "Lnet/minecraft/InventoryCrafting;getEventHandler()Lnet/minecraft/Container;"), locals = LocalCapture.CAPTURE_FAILSOFT, cancellable = true)
    private void repairArmor(InventoryCrafting par1InventoryCrafting, World par2World, EntityPlayer player, CallbackInfoReturnable<CraftingResult> cir, int var3, ItemStack var4, ItemStack var5, int var6) {
        if (var3 != 2 || var4 == null || var5 == null) return;
        if (!Platform.isExperimental()) return;
        CraftingResult match = Handlers.Crafting.repairArmor(player, var4, var5);
        if (match == null) {
            cir.setReturnValue(null);
            return;
        }
        if (CraftingResultAccess.isRepair(match)) {
            cir.setReturnValue(match);
        }
    }
}
