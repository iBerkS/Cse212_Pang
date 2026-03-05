import java.awt.image.BufferedImage;
import java.util.List;
import java.util.ArrayList;

public class LvlData {
    private List<Bubble> bubbles;
    private BufferedImage background;
    public LvlData(BufferedImage backgroundP , List<Bubble> bubbles)
    {
        this.background = backgroundP;
        this.bubbles = bubbles;
    }
    public BufferedImage getBackgroundP(){return background;}
    public List<Bubble> getBubbles(){return bubbles;}

}
