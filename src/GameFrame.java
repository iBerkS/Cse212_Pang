import javax.swing.*;

public class GameFrame extends JFrame{

    public String version = "v0.4 non-playable";

    public GameFrame(){//constructor
        setTitle("Pang Game " + version);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800 , 600);
        setLocationRelativeTo(null);//Adjusts game screen to the middle of the screen.
        setResizable(false);

        setJMenuBar(new MenuBar(this));//implement menubar later
        //add(new GamePanel()); //OYUNU TEST EDECEGINDE COMMENTI SIL

        setVisible(true);//RUN GAME FRAME
    }

}
