import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

public class GamePanel extends JPanel implements KeyListener , ActionListener{
    public static final int FRAME_WIDTH = 800;
    public static final int FRAME_HEIGHT = 600;
    public static final int WALL_LEFT_X  = 16;
    public static final int WALL_RIGHT_X = 16;

    private long levelStartTime;
    private final long collisionProtectionMillis = 1500;
    private BufferedImage heartIcon;
    private JFrame pFrame;
    private Difficulty difficulty;
    private int curLvl;
    private BufferedImage background;


    private Timer timer;
    private boolean levelCompleteFlag = false;

    private Player player;
    private List<Bubble> bubbles;
    private List<Arrow> arrows;

    private int lives = 3;
    private int score = 0;

    private long lastShotTime = 0;
    private final long shootCooldown = 120; // 400ms (karakter atis hizini buradan buffla/nerfle)

    private long lastHitTime = 0;   //GRACE PERIOD TARZI BISEY
    private final long hitCooldown = 1000; // 1000ms = 1s boyunca oyuncu hasar alinca olmicek

    //gameplay timing seyi icin
    private int totalTime;
    private int timeLeft;   //kalan zaman
    private long lastTimeChecked;

    private BufferedImage zenciMertRawImage;
    private final String EASTER_EGG_CODE = "zencimert";
    private StringBuilder keyBuffer = new StringBuilder();
    private boolean easterEggActive = false;

    public GamePanel(JFrame pFrame , int level){
        try {
            zenciMertRawImage = ImageIO.read(new File("assets/Easter/zencimert.png"));
        } catch (IOException e) {
            zenciMertRawImage = null;
        }

        this.levelStartTime = System.currentTimeMillis();
        this.pFrame = pFrame;
        this.curLvl = level;
        this.totalTime = 90;
        this.timeLeft = totalTime;
        this.lastTimeChecked = System.currentTimeMillis();
        this.heartIcon = AssetLoader.loadImage("assets/PangAssets/heart.png");
        LvlData data = LvlManager.getLvl(curLvl);
        background = data.getBackgroundP();

        player = new Player(400 , 500);
        arrows = new ArrayList<>();
        bubbles = new ArrayList<>(data.getBubbles());

        Difficulty diff = UserSess.getDifficulty();
        lives = (diff == Difficulty.PEACEFUL) ? 999 : 3;

        timer = new Timer(16, this);
        timer.start();

        setFocusable(true);
        requestFocusInWindow();
        addKeyListener(this);
    }
    public void startTimer() {
        if (timer != null) {
            timer.stop();
        }
        timer = new Timer(16, this);
        timer.start();
    }

    private void drawHUD(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        int hudHeight = 40;       // Bant yüksekliği
        int hudY      = 0;        // Ekranın en üstünde
        int hudAlpha  = 150;      // 0-255 arası (ne kadar düşükse o kadar şeffaf)

        // 1. Bantı çiz
        g2.setColor(new Color(0, 0, 0, hudAlpha));
        g2.fillRect(0, hudY, FRAME_WIDTH, hudHeight);

        // 2. Metin / ikon çizimleri için ayarlar
        g2.setFont(new Font("Arial", Font.BOLD, 18));
        g2.setColor(Color.WHITE);
        FontMetrics fm = g2.getFontMetrics();

        // Solda: Score
        String scoreText = "Score: " + score;
        int scoreX = 10;
        int scoreY = hudY + (hudHeight + fm.getAscent()) / 2 - 4;
        g2.drawString(scoreText, scoreX, scoreY);

        // Ortada: Time (saniye)
        String timeText = "Time: " + timeLeft;
        int timeWidth = fm.stringWidth(timeText);
        int timeX = (FRAME_WIDTH - timeWidth) / 2;
        int timeY = scoreY;
        g2.drawString(timeText, timeX, timeY);

        // Sagda: Lives (kalp ikonlari)
        // Eger debug (PEACEFUL) ise “∞” karakteriyle gosterelim, yoksa kalp ikonu tekrarli gosterelim
        if (difficulty == Difficulty.PEACEFUL) {
            String livesText = "Lives: ∞";
            int livesWidth = fm.stringWidth(livesText);
            int livesX = FRAME_WIDTH - livesWidth - 10;
            int livesY = scoreY;
            g2.drawString(livesText, livesX, livesY);
        } else {
            int heartSize = 16;                  //
            int gapBetweenHearts = 4;            //
            int totalHeartsW = lives * heartSize + (lives - 1) * gapBetweenHearts;
            int startX = FRAME_WIDTH - totalHeartsW - 10;
            int yPos = hudY + (hudHeight - heartSize) / 2;

            for (int i = 0; i < lives; i++) {
                int x = startX + i * (heartSize + gapBetweenHearts);
                g2.drawImage(heartIcon, x, yPos, heartSize, heartSize, null);
            }
        }

        g2.dispose();
    }


    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (background != null) {
            g.drawImage(background, 0, 0, this.getWidth(), this.getHeight(), null);
        }

        player.draw(g);
        for (Bubble b : bubbles)b.draw(g);
        for (Arrow a : arrows)a.draw(g);

        /*
        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 700, 30);
        g.drawString("Lives: " + lives, 20, getHeight()-20);

        String t = "Time: " + timeLeft + "s";
        int w = g.getFontMetrics().stringWidth(t);
        g.drawString(t, getWidth() - w - 20, 30);

        g.drawString("Level: " + curLvl, 350, 60);*/

        /*String bonusText = "Last Bonus: " + lastBonus;
        int bw = g.getFontMetrics().stringWidth(bonusText);
        g.drawString(bonusText, getWidth() - bw - 20, getHeight() - 20);*/
        drawHUD(g);
    }



    @Override
    public void actionPerformed(ActionEvent e){
        player.update();
        for(Bubble b : bubbles)b.update();
        for(Arrow a : arrows)a.update();
        /*  collide ve ekrandan giden ok kontrolu  */
        checkCollisions();
        arrows.removeIf(a -> a.getBounds().y + a.getBounds().height < 0);
        /*  bubble control  */
        if(!levelCompleteFlag && bubbles.isEmpty() && timeLeft > 0 && lives > 0){
            levelCompleteFlag = true;
            timer.stop();
            SwingUtilities.invokeLater(()->{
                JOptionPane.showMessageDialog(this, "Level " + curLvl + " Complete!");
                if(curLvl < LvlManager.totalLvls()){
                    pFrame.getContentPane().removeAll();
                    pFrame.add(new GamePanel(pFrame, curLvl + 1));
                    pFrame.revalidate();
                    pFrame.repaint();
                }else{
                    ScoreManagement.saveScore(UserSess.getCurUser(), score);
                    JOptionPane.showMessageDialog(this, "All Levels Complete! Final Score: " + score);
                    System.exit(0);
                }
            });
            return;
        }
        /*  zaman ve can kontrolu  */
        long curTime = System.currentTimeMillis();
        if (curTime - lastTimeChecked >= 1000) {
            --timeLeft;
            lastTimeChecked = curTime;

            if (timeLeft <= 0 && !levelCompleteFlag) {
                levelCompleteFlag = true;
                timer.stop();
                SwingUtilities.invokeLater(() -> {
                    JOptionPane.showMessageDialog(this, "Level " + curLvl + " Complete!");
                    pFrame.getContentPane().removeAll();
                    pFrame.add(new GamePanel(pFrame, curLvl + 1));
                    pFrame.revalidate();
                    pFrame.repaint();
                });
                return;
            }
            if (lives <= 0) {
                timer.stop();
                ScoreManagement.saveScore(UserSess.getCurUser(), score);
                JOptionPane.showMessageDialog(this, "Game Over! Your score: " + score);
                System.exit(0);
                return;
            }
        }

        //Panel repaint
        repaint();
    }

    private void checkCollisions(){
        List<Bubble> bubblesAdd = new ArrayList<>();
        List<Bubble> bubblesRemove = new ArrayList<>();
        List<Arrow> arrowsRemove = new ArrayList<>();

        //arrow bubble hitbox carpismasi
        for(Arrow a : arrows){
            for(Bubble b : bubbles){
                if(a.getBounds().intersects(b.getBounds())){
                    arrowsRemove.add(a);
                    bubblesRemove.add(b);
                    score += 1;
                    if(b.getSize() != Bubble.Size.S)bubblesAdd.addAll(b.split());
                }
            }
        }
        //player bubble hitbox carpismasi
        Rectangle playerRect = new Rectangle(player.getX(), player.getY(), player.getWidth(), 20);
        long currentTime = System.currentTimeMillis();
        for(Bubble b : bubbles){
            if(b.getBounds().intersects(playerRect)){
                if (currentTime - lastHitTime >= hitCooldown) {
                    --lives;
                    lastHitTime = currentTime;}
//                bubblesRemove.add(b);
//                if(b.getSize() != Bubble.Size.S)bubblesAdd.addAll(b.split());
            }
        }
        arrows.removeAll(arrowsRemove);
        bubbles.removeAll(bubblesRemove);
        bubbles.addAll(bubblesAdd);
        if (lives <= 0) {
            timer.stop();
            SwingUtilities.invokeLater(() -> {
                ScoreManagement.saveScore(UserSess.getCurUser(), score);
                JOptionPane.showMessageDialog(this, "Game Over! Your score: " + score);
                System.exit(0);
            });
        }
    }

    @Override
    public void keyPressed(KeyEvent e){
        int key = e.getKeyCode();

        if(key == KeyEvent.VK_LEFT || key == KeyEvent.VK_A) player.setLeft(true);   // A & <- == setLeft
        if(key == KeyEvent.VK_RIGHT || key == KeyEvent.VK_D) player.setRight(true);   // D & -> == setRight
        if (key == KeyEvent.VK_SPACE) {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastShotTime >= shootCooldown) {
                arrows.add(new Arrow(player.getX() + player.getWidth() / 2, player.getY()));
                lastShotTime = currentTime;
                // SoundManager.playShoot(); // ileride
            }
        }
        char ch = e.getKeyChar();
        if (Character.isLetter(ch)) {
            keyBuffer.append(Character.toLowerCase(ch));
            if (keyBuffer.length() > EASTER_EGG_CODE.length()) {
                keyBuffer.deleteCharAt(0);
            }
            checkEasterEgg();
        }
    }

    @Override
    public void keyReleased(KeyEvent e){
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_A) {
            player.setLeft(false);
        }
        if (key == KeyEvent.VK_RIGHT || key == KeyEvent.VK_D) {
            player.setRight(false);
        }
    }
    @Override
    public void keyTyped(KeyEvent e) {}

    private void checkEasterEgg() {
        if (!easterEggActive && keyBuffer.toString().endsWith(EASTER_EGG_CODE)) {
            easterEggActive = true;
            if (zenciMertRawImage != null) {
                Bubble.activateEasterEgg(zenciMertRawImage);
            }
            //showEasterEggDialog();
        }
    }
}
