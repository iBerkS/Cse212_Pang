import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class LvlManager {

    private static List<LvlData> levels = new ArrayList<>();

    static
    {
        AssetLoader.loadAll(); // İlk başta assetleri yükle

        List<Bubble> lvl1Bubbles = new ArrayList<>();
        lvl1Bubbles.add(new Bubble(300, 250, Bubble.Size.XL));
        BufferedImage bg1 = AssetLoader.getBackground(0);
        levels.add(new LvlData(bg1, lvl1Bubbles));

        List<Bubble> lvl2Bubbles = new ArrayList<>();
        lvl2Bubbles.add(new Bubble(150, 150, Bubble.Size.L));
        lvl2Bubbles.add(new Bubble(300, 150, Bubble.Size.M));
        lvl2Bubbles.add(new Bubble(450, 150, Bubble.Size.M));
        lvl2Bubbles.add(new Bubble(600, 150, Bubble.Size.L));
        BufferedImage bg2 = AssetLoader.getBackground(0);
        levels.add(new LvlData(bg2, lvl2Bubbles));

        List<Bubble> lvl3Bubbles = new ArrayList<>();
        lvl3Bubbles.add(new Bubble(100, 150, Bubble.Size.XL));
        //lvl3Bubbles.add(new Bubble(200, 250, Bubble.Size.M));
        lvl3Bubbles.add(new Bubble(300, 150, Bubble.Size.L));
        //lvl3Bubbles.add(new Bubble(400, 250, Bubble.Size.M));
        lvl3Bubbles.add(new Bubble(500, 150, Bubble.Size.XL));
        BufferedImage bg3 = AssetLoader.getBackground(0);
        levels.add(new LvlData(bg3, lvl3Bubbles));

        List<Bubble> lvl4Bubbles = new ArrayList<>();
        lvl4Bubbles.add(new Bubble(300, 50, Bubble.Size.XL));
        lvl4Bubbles.add(new Bubble(150, 50, Bubble.Size.XL));
        lvl4Bubbles.add(new Bubble(450, 50, Bubble.Size.XL));
        lvl4Bubbles.add(new Bubble(600, 50, Bubble.Size.XL));
        BufferedImage bg4 = AssetLoader.getBackground(0);
        levels.add(new LvlData(bg4, lvl4Bubbles));



        /*test amacli
        for (int i = 0; i < 4; i++) {
            List<Bubble> bubbles = new ArrayList<>();
            bubbles.add(new Bubble(300, 250, Bubble.Size.XL));
            bubbles.add(new Bubble(300, 250, Bubble.Size.XL));
            bubbles.add(new Bubble(300, 250, Bubble.Size.XL));
            BufferedImage bg = AssetLoader.getBackground(i);
            levels.add(new LvlData(bg, bubbles));
        }*/
     }

    public static LvlData getLvl(int level) {
        return levels.get(level-1);
    }

    public static int totalLvls() {
        return levels.size();
    }
}
