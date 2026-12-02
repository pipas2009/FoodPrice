
public class Layout {

    public static float screenWidth;
    public static float screenHeight;

    public static void update(float width, float height) {
        screenWidth = width;
        screenHeight = height;
    }

    public static float marginH() {
        return screenWidth * 0.0104f; // 20 / 1920
    }

    public static float sidebarWidth() {
        return screenWidth * 0.15625f; // 300 / 1920
    }

    public static float sidebarHeight() {
        return screenHeight * 0.6667f; // 720 / 1080
    }

    public static float logoWidth() {
        return sidebarWidth();
    }

    public static float logoHeight() {
        return screenHeight * 0.2778f; // 300 / 1080
    }

    public static float bannerWidth() {
        return screenWidth * 0.8125f; // 1560 / 1920
    }

    public static float bannerHeight() {
        return screenHeight * 0.2778f;
    }
}
