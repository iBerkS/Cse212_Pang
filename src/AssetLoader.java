import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AssetLoader {
    private static boolean loaded = false;
    private static List<BufferedImage> backgrounds = new ArrayList<>();
    private static BufferedImage sheet;

    public static void loadAll() {
        if (loaded) return;
        loaded = true;
        try {
            sheet = ImageIO.read(new File("assets/PangAssets/Backgrounds.png"));

            int totalRows = 28; // Kac satir oldugunu buradan ayarliyoruz
            int cols = 2;
            int w = sheet.getWidth() / cols;  // 396px
            int h = sheet.getHeight() / totalRows;  // 193px

            for (int row = 0; row < totalRows; row++) {
                for (int col = 0; col < cols; col++) {
                    BufferedImage sub = sheet.getSubimage(col * w, row * h, w, h);
                    backgrounds.add(sub);
                }
            }


        } catch (IOException e) {
            System.out.println("Arkaplan yuklenemedi: " + e.getMessage());
        }
    }

    public static BufferedImage getBackground(int level) {
        int idx = level % backgrounds.size();
        return backgrounds.get(idx);
    }

    public static BufferedImage loadImage(String path) {
        try {
            return ImageIO.read(new File(path));
        } catch (IOException e) {
            System.out.println("Couldn't load image: " + path);
            return null;
        }
    }

}
