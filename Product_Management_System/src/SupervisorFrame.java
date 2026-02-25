
import java.awt.*;
import javax.swing.*;
public class SupervisorFrame extends JFrame
{
    public SupervisorFrame()
    {
        Dimension screenSize=Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth=screenSize.width;
        int screenHeight=screenSize.height;
        setTitle("Production Supervisor");
        setSize(screenWidth,screenHeight);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel=new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20,150,20,150));
        JButton stockBtn=new JButton("Stock Management");
        JButton productionBtn=new JButton("Production Lines & Tasks");
        JButton backBtn=new JButton("Back");
        Dimension buttonSize=new Dimension(400,2000);
        stockBtn.setMaximumSize(buttonSize);
        productionBtn.setMaximumSize(buttonSize);
        backBtn.setMaximumSize(buttonSize);
        stockBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        productionBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(Box.createVerticalGlue());
        panel.add(stockBtn);
        panel.add(Box.createRigidArea(new Dimension(0,40)));
        panel.add(productionBtn);
        panel.add(Box.createRigidArea(new Dimension(0,60)));
        panel.add(backBtn);
        panel.add(Box.createVerticalGlue());
        add(panel);
        setLocationRelativeTo(null);
        setVisible(true);
        stockBtn.addActionListener(e->
        {
            dispose();
            new StockManagementFrame();
        });
        productionBtn.addActionListener(e->
        {
            dispose();
            new ProductionManagementFrame();
        });
        backBtn.addActionListener(e->
        {
            dispose();
            new LoginFrame();
        });
    }
}