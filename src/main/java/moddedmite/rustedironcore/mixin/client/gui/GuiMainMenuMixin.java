package moddedmite.rustedironcore.mixin.client.gui;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import moddedmite.rustedironcore.api.util.StringUtil;
import net.minecraft.ChatMessageComponent;
import net.minecraft.EnumChatFormatting;
import net.minecraft.GuiMainMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(GuiMainMenu.class)
public class GuiMainMenuMixin {
    @Unique
    private static String ric$homepage;

    @ModifyConstant(method = {"confirmClicked", "mouseClicked"}, constant = @Constant(stringValue = "http://minecraft-is-too-easy.com"), require = 2)
    private String modifyURI(String constant) {
        return ric$homepage;
    }

    @ModifyConstant(method = "drawScreen", constant = @Constant(stringValue = "MITE Resource Pack 1.6.4 needs to be installed!"))
    private String translate(String constant) {
        return ChatMessageComponent.createFromTranslationKey("ric.gui.resourcepacks.info").toString();
    }

    // Only replace the MITE message, leaving the other link and both final assignments intact.
    @ModifyExpressionValue(method = "<clinit>",
            slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=minecraft-is-too-easy.com"),
                    to = @At(value = "FIELD", target = "Lnet/minecraft/GuiMainMenu;field_96138_a_MITE:Ljava/lang/String;")),
            at = @At(value = "INVOKE", target = "Ljava/lang/StringBuilder;toString()Ljava/lang/String;"),
            require = 1, allow = 1)
    private static String ric$translateWebsite(String original) {
        ric$homepage = "zh_cn".equalsIgnoreCase(StringUtil.getCurrentLanguage())
                ? "https://minecraftistooeasy.github.io/" : "https://avernite.ca/MITE/";
        return ChatMessageComponent.createFromTranslationKey("ric.gui.resourcepacks.info.website.1") + " "
                + EnumChatFormatting.UNDERLINE + ric$homepage + EnumChatFormatting.RESET + " "
                + ChatMessageComponent.createFromTranslationKey("ric.gui.resourcepacks.info.website.2");
    }
}
