import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Bubble {

    public enum Size {XL , L , M , S}

    private Size size;
    private double x , y;
    private double dx = 3;
    private double dy = -5;
    private int diameter;
    private static final double MIN_BOUNCE_SPEED = 10.0;
    private static boolean easterEggActive = false;
    private static BufferedImage zenciMert = null;

    public Bubble(double x , double y , Size size){
        this.x = x;this.y = y;this.size = size;
        this.diameter = getSizePx();
    }
    public static void activateEasterEgg(BufferedImage img) {
        zenciMert = img;
        easterEggActive = true;
    }
    public static void deactivateEasterEgg() {
        easterEggActive = false;
        zenciMert = null;
    }
    public void update(){
        final double GRAVITY = 0.2;
        dy += GRAVITY;
        x += dx;    y += dy;

        if (x <= GamePanel.WALL_LEFT_X)
        {
            x = GamePanel.WALL_LEFT_X;
            dx = -dx;
        }
        int maxX = GamePanel.FRAME_WIDTH - GamePanel.WALL_RIGHT_X - diameter;
        if (x >= maxX) {
            x = maxX;
            dx = -dx;
        }
        if (y <= 0) {
            y = 0;
            dy = -dy;
        }
        int floorY = GamePanel.FRAME_HEIGHT;
        if (y + diameter >= floorY) {
            y = floorY - diameter;
            //dy = -dy * 3 / 4;
            double newDy = -Math.abs(dy) * 0.75;
            if (Math.abs(newDy) < MIN_BOUNCE_SPEED) {
                dy = -MIN_BOUNCE_SPEED;
            }else{
                dy = newDy;
            }
        }
    }
    public void draw(Graphics g){
        if (easterEggActive && size == Size.XL && zenciMert != null) {
            g.drawImage(zenciMert, (int)x, (int)y, diameter, diameter, null);
            return;
        }
        g.setColor(Color.red);
        g.fillOval((int)x , (int)y , diameter , diameter);
    }
    public int getSizePx(){
        switch (size){
            case XL: return 120;
            case L: return 80;
            case M: return 50;
            case S: return 25;
        }
        return 0;
    }
    public Rectangle getBounds() {
        return new Rectangle((int)x, (int)y, diameter, diameter);
    }
/* ****************************************************************************************************************** */
    public ArrayList<Bubble> split() {
        ArrayList<Bubble> newBubbles = new ArrayList<>();
        Size newSize = null;
        switch (size) {
            case XL: newSize = Size.L; break;
            case L: newSize = Size.M; break;
            case M: newSize = Size.S; break;
        }if (newSize != null) {
            Bubble b1 = new Bubble(x, y, newSize);
            Bubble b2 = new Bubble(x, y, newSize);
            b1.diameter = b1.getSizePx();
            b2.diameter = b2.getSizePx();
            b1.dy = -5;
            b2.dy = -5;
            b1.dx = 3;
            b2.dx = -3;
            newBubbles.add(b1);
            newBubbles.add(b2);
        }
        return newBubbles;
    }

    public int getX(){return (int) x;}
    public int getY(){return (int) y;}
    public Size getSize(){return size;}
    public double getDx() {
        return dx;
    }
    public double getDy() {
        return dy;
    }
    public void setDx(double dx){this.dx = dx;}
    public void setDy(double dy){this.dy = dy;}
}
