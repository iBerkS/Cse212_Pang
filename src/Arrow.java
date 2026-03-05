import java.awt.*;

public class Arrow {

    private int speed = 10;
    private int height = 20;
    private int x , y;

    public Arrow(int x , int y){
        this.x = x; this.y = y;
    }

    public void update(){
        y -= speed;
    }

    public void draw(Graphics g){
        g.setColor(Color.white);
        g.fillRect(x-2 , y , 4 , height);
    }

    public Rectangle getBounds(){return new Rectangle(x-2 , y , 4 , height);}

}
