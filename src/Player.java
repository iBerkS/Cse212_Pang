import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Player {

    private int x , y;
    private int width, height;
    private int speed = 8 ;  //Demoda burayi degistir
    private boolean left , right;
    private BufferedImage sprite;

    public Player(int x , int y){
        this.x = x;
        this.y = y;

        width = 50;
        height = 40;

        try {
            sprite = ImageIO.read(new File("assets/PangAssets/lazyplayer.png"));
        } catch (IOException e) {
            e.printStackTrace();
            sprite = null;
        }

    }


    public void update(){
        if(left)    x -= speed;
        if(right)   x += speed;

        if(x < 0)   x = 0;
        if(x > 800 - 50)    x = 800 - 50;   //EKRAN SINIRI
    }

    public void draw(Graphics g){
        if (sprite != null) {
            g.drawImage(sprite, x, y, width, height, null);
        } else {
            g.setColor(Color.YELLOW);
            g.fillRect(x, y, width, height);
        }
    }

    public int getWidth(){return 50;}
    public int getX(){return x;}
    public int getY(){return y;}

    public void setLeft(boolean left){this.left = left;}
    public void setRight(boolean right){this.right = right;}
    public boolean isLeft(){return left;}
    public boolean isRight(){return right;}

    public void moveLeft() {
        x -= 5;
        if (x < GamePanel.WALL_LEFT_X) {
            x = GamePanel.WALL_LEFT_X;
        }
    }

    public void moveRight() {
        x += 5;
        int maxX = GamePanel.FRAME_WIDTH - GamePanel.WALL_RIGHT_X - width;
        if (x > maxX) {
            x = maxX;
        }
    }
}
