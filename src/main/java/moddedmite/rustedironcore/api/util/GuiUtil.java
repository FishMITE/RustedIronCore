package moddedmite.rustedironcore.api.util;

import org.lwjglx.opengl.Display;

public class GuiUtil {
    public static void setWindowTitle(String title) {
        Display.setTitle(title);
    }

    public static String getWindowTitle() {
        return Display.getTitle();
    }
}
