import javax.swing.*;

public class LoginWindow extends JFrame{

    private JFrame pFrame;

    public LoginWindow(JFrame pFrame){
        this.pFrame = pFrame;
        /* ********************************************************************************************************** */
        setTitle("Login");
        setSize(300 , 150);
        setLayout(null);
        setLocationRelativeTo(null);
        /* ********************************************************************************************************** */
        JLabel userLbl = new JLabel("Username: ");
        userLbl.setBounds(10 , 10 , 80 , 25);
        add(userLbl);
        /* ********************************************************************************************************** */
        JTextField userTF = new JTextField();
        userTF.setBounds(100 , 10 , 160 , 25);
        add(userTF);
        /* ********************************************************************************************************** */
        JLabel passLbl = new JLabel("Password: ");
        passLbl.setBounds(10 , 40 , 80 , 25);
        add(passLbl);
        /* ********************************************************************************************************** */
        JPasswordField passTF = new JPasswordField();
        passTF.setBounds(100 , 40 , 160 , 25);
        add(passTF);
        /* ********************************************************************************************************** */
        JButton loginBtn = new JButton("Login!");
        loginBtn.setBounds(100, 80, 160, 25);
        add(loginBtn);
        /* ********************************************************************************************************** */
        loginBtn.addActionListener(e->{
            String username = userTF.getText();
            String password = new String(passTF.getPassword());
            if(UserManager.validateLogin(username , password)){
                JOptionPane.showMessageDialog(this , "Login Successful. Welcome " + username + "!");
                //edit2:ekledim bknz line38
                UserSess.login(username);
                dispose();
                //EDIT: sonra oturum kaydi ekle
                //edit3: oyun baslatma butonu yuzunden buraya da bisiler ekliyorum gpt sagolsun bknz line 42 - 51
                SwingUtilities.invokeLater(()-> {
                    pFrame.getContentPane().removeAll();
                    pFrame.add(new StartGameSyst(pFrame));
                    pFrame.revalidate();
                    pFrame.repaint();
                });
            }else{
                JOptionPane.showMessageDialog(this , "Invalid username or password.:(");
            }
        });
        setVisible(true);
    }

}
