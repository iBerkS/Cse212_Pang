import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class MenuBar extends JMenuBar{

    public MenuBar(JFrame pFrame){
        /* ********************************************************************************************************** */
        JMenu gameMenu = new JMenu("Game");
        JMenuItem newI = new JMenuItem("New");
        newI.addActionListener(e->{
            if(!(UserSess.isLogged()))new LoginWindow(pFrame);
            else{
                pFrame.getContentPane().removeAll();
                pFrame.add(new GamePanel(pFrame , 1));

                pFrame.repaint();
                pFrame.revalidate();
            }
        });gameMenu.add(newI);
        add(gameMenu);
        JMenuItem quitItem = new JMenuItem("Quit");
        JMenuItem regItem = new JMenuItem("Register");
        JMenuItem loginItem = new JMenuItem("Log in");

        regItem.addActionListener(e -> new RegisterWindow());  /*->ChatGPT recommends me to use lambda here*/
        loginItem.addActionListener(e -> new LoginWindow(pFrame));
        quitItem.addActionListener(e -> System.exit(0));

        gameMenu.add(regItem);
        gameMenu.add(loginItem);
        gameMenu.add(quitItem);
        add(gameMenu);
        /* ********************************************************************************************************** */
        JMenu optionsMenu = new JMenu("Options");
        add(optionsMenu);

        //Sonra doldur. tamam geldim difficultyi koyucam

        JMenu difficultyMenu = new JMenu("Difficulty(WIP!)");
        optionsMenu.add(difficultyMenu);
        ButtonGroup diffGroup = new ButtonGroup();
        for(Difficulty d : Difficulty.values()){
            JRadioButtonMenuItem item = new JRadioButtonMenuItem(d.getDisplayDiff());
            item.addActionListener(e -> UserSess.setDifficulty(d));
            difficultyMenu.add(item);
            diffGroup.add(item);
            if(UserSess.getDifficulty() == d){
                item.setSelected(true);
            }
        }

        JMenuItem historyItem = new JMenuItem("History");
        historyItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(!UserSess.isLogged()){
                    JOptionPane.showMessageDialog(pFrame , "Please log in first!" , "ERROR" , JOptionPane.WARNING_MESSAGE);
                    return;
                }
                String curUser = UserSess.getCurUser();
                List<String[]> hist = ScoreManagement.getHistory(curUser);
                new HistoryDialog(pFrame, hist).setVisible(true);
            }
        });
        optionsMenu.add(historyItem);


        JMenuItem hiScoreItem = new JMenuItem("Highscores");
        hiScoreItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<String[]> topScores = ScoreManagement.getHighScores(10);
                new HighScoreDialog(pFrame , topScores).setVisible(true);
            }
        });
        optionsMenu.add(hiScoreItem);

        /* ********************************************************************************************************** */
        JMenu helpMenu = new JMenu("Help");

        JMenuItem aboutItem = new JMenuItem("about me");
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(pFrame,
                "Ibrahim Berk Suren~\n20230702032\nibrahimberk.suren@std.yeditepe.edu.tr",
                "About", JOptionPane.INFORMATION_MESSAGE));

        helpMenu.add(aboutItem);
        add(helpMenu);
        /* ********************************************************************************************************** */


    }

}
