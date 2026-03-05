import javax.swing.*;

public class RegisterWindow extends JFrame{

    public RegisterWindow(){
        /* ********************************************************************************************************** */
        setTitle("Register");
        setSize(300 , 150);
        setLayout(null);    //biz halledicez layoutu raad
        setLocationRelativeTo(null);    //ekranin ortasinda cikmasi icin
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
        JButton regBtn = new JButton("Register!");
        regBtn.setBounds(100 , 80 , 160 , 25);
        add(regBtn);

        regBtn.addActionListener(e->{
            String username = userTF.getText();
            String password = new String(passTF.getPassword());
            UserManager.registerUser(username , password);

            JOptionPane.showMessageDialog(this , "Registration successful. Welcome " + username + "!");
            dispose();
        });
        setVisible(true);
        /* ********************************************************************************************************** */
    }

}
