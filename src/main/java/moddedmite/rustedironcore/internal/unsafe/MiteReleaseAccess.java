package moddedmite.rustedironcore.internal.unsafe;

public class MiteReleaseAccess {
    public static boolean isExperimental() {
        // fish.mod.json restricts this build to R196. Loading Minecraft here
        // would resolve a Mixin target while the plugin is still preparing it.
        return true;
    }
}
