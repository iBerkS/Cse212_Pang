import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class StartGameSyst extends JPanel{

    private JFrame pFrame;
    private JButton START;
    private JLabel countdown;
    private BufferedImage goPNG;
    private BufferedImage[] countdownPNGs;
    private long startTime;

    public StartGameSyst(JFrame frfr){
        countdown = new JLabel("", SwingConstants.CENTER);
        countdown.setFont(new Font("Arial", Font.BOLD, 60));
        add(countdown, BorderLayout.NORTH);
        setBackground(Color.BLACK);
        countdown.setForeground(Color.WHITE);


        this.pFrame = frfr;
        setLayout(null);//gride gecebilirim belki ama en ortada olsun istiyom edit2:nulla gectim
        setBackground(Color.black);

        START = new JButton();
        START.setText("START GAME!");
        START.setFont(new Font("Comic Sans MS" , Font.BOLD , 30));
        START.setBounds(250 , 200 , 300 , 100);
        add(START);

        countdownPNGs = new BufferedImage[3];
        countdownPNGs[0] = AssetLoader.loadImage("assets/StartGameSyst/3.png");
        countdownPNGs[1] = AssetLoader.loadImage("assets/StartGameSyst/2.png");
        countdownPNGs[2] = AssetLoader.loadImage("assets/StartGameSyst/1.png");

        goPNG = AssetLoader.loadImage("assets/StartGameSyst/go.png");

        START.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startCountdown();//Hemen altta kodlucam, bir de lambda kullanmadan da yapmis olayim
            }
        });
    }

    private void startCountdown() {
        START.setEnabled(false);
        START.setVisible(false);

        //burada biraz yardim aldim
        startTime = System.currentTimeMillis();
        Timer repaintTimer = new Timer(50, e -> repaint());
        repaintTimer.start();

        Timer mainCountdown = new Timer(4000, e -> {
            repaintTimer.stop();
            showGo();
        });
        mainCountdown.setRepeats(false);
        mainCountdown.start();
    }

    private void showGo() {
        repaint();
        Timer goDelay = new Timer(500, e -> startGame());
        goDelay.setRepeats(false);
        goDelay.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (!START.isVisible()) {
            int centerX = getWidth() / 2 - 100;
            int centerY = getHeight() / 2 - 100;
            int countdownStep = getCurCountdown();

            if (countdownStep < 3) {
                g.drawImage(countdownPNGs[countdownStep], centerX, centerY, 200, 200, null);
            } else {
                g.drawImage(goPNG, centerX, centerY, 200, 200, null);
            }
        }
    }
    private int getCurCountdown() {
        long elapsed = System.currentTimeMillis() - startTime;
        return (int)(elapsed / 1000);
    }//buraya kadar


    private void startGame(){
        pFrame.getContentPane().removeAll();
        GamePanel gamePanel = new GamePanel(pFrame , 1);
        gamePanel.requestFocusInWindow();
        pFrame.add(gamePanel);
        pFrame.revalidate();pFrame.repaint();

        // Focus problemi icin:
        SwingUtilities.invokeLater(() -> gamePanel.requestFocusInWindow());
        gamePanel.startTimer();
    }

}
