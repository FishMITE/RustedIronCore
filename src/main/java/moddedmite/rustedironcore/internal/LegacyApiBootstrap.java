package moddedmite.rustedironcore.internal;

import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
import net.xiaoyu233.fml.relaunch.Launch;

/** FishLoader 4.0.2 delegates its own package to the parent except for explicitly allowed classes. */
public final class LegacyApiBootstrap implements PreLaunchEntrypoint {
    @Override
    public void onPreLaunch() {
        var loader = Launch.knotLoader;
        loader.whitelistClassPrefix("net.xiaoyu233.fml.util.Utils");
        loader.whitelistClassPrefix("net.xiaoyu233.fml.util.IdUtil");
        loader.whitelistClassPrefix("net.xiaoyu233.fml.Translations");
        loader.whitelistClassPrefix("net.xiaoyu233.fml.reload.transform.StringTranslateAccessor");
        loader.whitelistClassPrefix("net.xiaoyu233.fml.reload.transform.util.CraftingManagerInvoker");
    }
}
