
import java.awt.*;
import javax.swing.*;
public class LoginFrame extends JFrame 
{
    public LoginFrame() 
    {
        Dimension screenSize=Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth=screenSize.width;
        int screenHeight=screenSize.height;
        setTitle("Factory System-Login");
        setSize(screenWidth,screenHeight);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel=new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20,150,20,150));
        JLabel userLabel=new JLabel("Username:");
        JTextField userField=new JTextField();
        JLabel passLabel=new JLabel("Password:");
        JPasswordField passField=new JPasswordField();
        JButton loginButton=new JButton("Login");
        Dimension fieldSize=new Dimension(400,2000);
        userField.setMaximumSize(fieldSize);
        passField.setMaximumSize(fieldSize);
        loginButton.setMaximumSize(new Dimension(400,2000));
        userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        userField.setAlignmentX(Component.CENTER_ALIGNMENT);
        passLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        passField.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(Box.createVerticalGlue());
        panel.add(userLabel);
        panel.add(Box.createRigidArea(new Dimension(0,20)));
        panel.add(userField);
        panel.add(Box.createRigidArea(new Dimension(0,30)));
        panel.add(passLabel);
        panel.add(Box.createRigidArea(new Dimension(0,20)));
        panel.add(passField);
        panel.add(Box.createRigidArea(new Dimension(0,40)));
        panel.add(loginButton);
        panel.add(Box.createVerticalGlue());
        add(panel);
        setLocationRelativeTo(null);
        setVisible(true);
        loginButton.addActionListener(e->
        {
            String username=userField.getText();
            String password=new String(passField.getPassword());
            if(username.equals("Director@gmail.com")&&password.equals("Director@gmail.com")) 
            {
                dispose();
                new DirectorFrame();
            } 
            else if(username.equals("Supervisor@gmail.com")&&password.equals("Supervisor")) 
            {
                dispose();
                new SupervisorFrame();
            }
            else 
            {
                ErrorLogger.log("username or password is incorrect");
                JOptionPane.showMessageDialog(null,"username or password is incorrect");
            }
        });
    }
}
