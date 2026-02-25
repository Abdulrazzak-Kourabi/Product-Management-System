
import java.awt.*;
import java.util.*;
import javax.swing.*;
import java.util.List;
import javax.swing.border.EmptyBorder;
public class ProductionManagementFrame extends JFrame 
{
    public ProductionManagementFrame() 
    {
        setTitle("Production Management");
        setSize(1920,1080);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel=new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(40,60,60,60));
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JButton btn23=new JButton("23 add a task");
        JButton btn24=new JButton("24 remove a task");
        JButton btn25=new JButton("25 cancel a task");
        JButton btn26=new JButton("26 add a task to a product line");
        JButton btn27=new JButton("27 playing a task");
        JButton btn28=new JButton("28 reserve an item");
        JButton btn29=new JButton("29 show existed items");
        JButton btn30=new JButton("30 show all products");
        JButton btn31=new JButton("31 show all finished products");
        JButton btn32=new JButton("32 show all tasks");
        JButton btn33=new JButton("33 show all product lines");
        JButton btn34=new JButton("34 show reserved items");
        JButton btn35=new JButton("35 show tasks for a specific product line");
        JButton btn36=new JButton("36 show tasks for a specific product");
        JButton btn37=new JButton("37 show product lines that executed specific tasks for a specific product");
        JButton btn38=new JButton("38 show finished products for a specific product line");
        JButton btn39=new JButton("39 show finished products for all product lines");
        JButton btn40=new JButton("40 show the most required product during a specific period for all product lines");
        JButton btn41=new JButton("41 find an item by id");
        JButton btn42=new JButton("42 find a product by id");
        JButton btn43=new JButton("43 find a product line by id");
        JButton btn44=new JButton("44 find a task by id");
        JButton btn45=new JButton("45 tasks classification");
        JButton backBtn = new JButton("Back");
        JButton buttons[]={btn23,btn24,btn25,btn26,btn27,btn28,btn29,btn30,btn31,btn32,btn33,btn34,btn35,btn36,btn37,btn38,btn39,btn40,btn41,btn42,btn43,btn44,btn45,backBtn};
        Dimension buttonSize=new Dimension(500,40);
        for(JButton btn:buttons) 
        {
            btn.setPreferredSize(buttonSize);
            btn.setMaximumSize(buttonSize);
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        }
        panel.add(Box.createVerticalGlue());
        for(JButton btn:buttons)
        {
            panel.add(btn);
            panel.add(Box.createRigidArea(new Dimension(0,2)));
        }
        panel.add(Box.createVerticalGlue());
        add(panel);
        setLocationRelativeTo(null);
        setVisible(true);
        backBtn.addActionListener(e-> 
        {
            dispose();
            new SupervisorFrame();
        });
        btn23.addActionListener(e->new AddTaskFrame());
        btn24.addActionListener(e->new RemoveTaskFrame());
        btn25.addActionListener(e->new CancelTaskFrame());
        btn26.addActionListener(e->new AddTaskToProductLineFrame());
        btn27.addActionListener(e->new PlayingTaskFrame());
        btn28.addActionListener(e->new ReserveItemFrame());
        btn29.addActionListener(e->new ShowExistedItemsFrame());
        btn30.addActionListener(e->new ShowAllProductsFrame());
        btn31.addActionListener(e->new ShowFinishedProductsFrame());
        btn32.addActionListener(e->new ShowAllTasksFrame());
        btn33.addActionListener(e->new ShowAllProductLinesFrame());
        btn34.addActionListener(e->new ShowReservedItemsFrame());
        btn35.addActionListener(e->new ShowTasksForSpecificProductLineFrame());
        btn36.addActionListener(e->new ShowTasksForSpecificProductFrame());
        btn37.addActionListener(e->new ShowProductLinesForSpecificTasksFrame());
        btn38.addActionListener(e->new ShowFinishedProductsForProductLineFrame());
        btn39.addActionListener(e->new ShowFinishedProductsForAllProductLinesFrame());
        btn40.addActionListener(e->new ShowMostRequiredProductFrame());
        btn41.addActionListener(e->new FindItemByIdFrame());
        btn42.addActionListener(e->new FindProductByIdFrame());
        btn43.addActionListener(e->new FindProductLineByIdFrame());
        btn44.addActionListener(e->new FindTaskByIdFrame());
        btn45.addActionListener(e->new TasksClassificationFrame());
    }
class AddTaskFrame extends JFrame
{
    public AddTaskFrame() 
    {
        setTitle("Add Task");
        setSize(600,420);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel=new JPanel();
        panel.setLayout(new GridLayout(11,2,10,10));
        panel.setBorder(new EmptyBorder(20,25,20,25));
        JTextField tfId=new JTextField();
        JTextField tfProductId=new JTextField();
        JTextField tfDesiredQty=new JTextField();
        JTextField tfAgent=new JTextField();
        JTextField tfStartDateY=new JTextField();
        JTextField tfStartDateM=new JTextField();
        JTextField tfStartDateD=new JTextField();
        JTextField tfDeliveryDateY=new JTextField();
        JTextField tfDeliveryDateM=new JTextField();
        JTextField tfDeliveryDateD=new JTextField();
        JButton addBtn=new JButton("Add Task");
        panel.add(new JLabel("Task ID"));
        panel.add(tfId);
        panel.add(new JLabel("Product ID"));
        panel.add(tfProductId);
        panel.add(new JLabel("Desired Quantity"));
        panel.add(tfDesiredQty);
        panel.add(new JLabel("Agent Name"));
        panel.add(tfAgent);
        panel.add(new JLabel("Start Date - Year"));
        panel.add(tfStartDateY);
        panel.add(new JLabel("Start Date - Month"));
        panel.add(tfStartDateM);
        panel.add(new JLabel("Start Date - Day"));
        panel.add(tfStartDateD);
        panel.add(new JLabel("Delivery Date - Year"));
        panel.add(tfDeliveryDateY);
        panel.add(new JLabel("Delivery Date - Month"));
        panel.add(tfDeliveryDateM);
        panel.add(new JLabel("Delivery Date - Day"));
        panel.add(tfDeliveryDateD);
        add(panel,BorderLayout.CENTER);
        add(addBtn,BorderLayout.SOUTH);
        addBtn.addActionListener(e-> 
        {
            try 
            {
                int id=Integer.parseInt(tfId.getText());
                int productId=Integer.parseInt(tfProductId.getText());
                int desiredQty=Integer.parseInt(tfDesiredQty.getText());
                String agent=tfAgent.getText();
                Product product=Factory.returnProductById(productId);
                Task task=new Task(id,product,desiredQty,agent,Integer.parseInt(tfStartDateY.getText()),Integer.parseInt(tfStartDateM.getText()),Integer.parseInt(tfStartDateD.getText()),Integer.parseInt(tfDeliveryDateY.getText()),Integer.parseInt(tfDeliveryDateM.getText()),Integer.parseInt(tfDeliveryDateD.getText()));
                Factory.addTask(task);
                dispose();
            }
            catch(ExceptionMessage eM) 
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(this, eM.getMessage());
            }
        });
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class RemoveTaskFrame extends JFrame 
{
    public RemoveTaskFrame() 
    {
        setTitle("Remove Task");
        setSize(400,200);
        setLayout(new FlowLayout());
        JLabel lblId=new JLabel("Task ID:");
        JTextField tfId=new JTextField(10);
        JButton removeBtn=new JButton("Remove");
        add(lblId);
        add(tfId); 
        add(removeBtn);
        removeBtn.addActionListener(e-> 
        {
            try 
            {
                int id=Integer.parseInt(tfId.getText());
                Factory.removeTask(id);
                dispose();
            } 
            catch(ExceptionMessage eM) 
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(null,eM.getMessage());
            }
        });
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class CancelTaskFrame extends JFrame 
{
    public CancelTaskFrame() 
    {
        setTitle("Cancel Task");
        setSize(400,200);
        setLayout(new FlowLayout());
        JLabel lblId=new JLabel("Task ID:");
        JTextField tfId=new JTextField(10);
        JButton cancelBtn=new JButton("Cancel");
        add(lblId); 
        add(tfId); 
        add(cancelBtn);
        cancelBtn.addActionListener(e->
        {
            try 
            {
                int id=Integer.parseInt(tfId.getText());
                Factory.cancelTask(id);
                dispose();
            } 
            catch(ExceptionMessage eM) 
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(null,eM.getMessage());
            }
        });
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class AddTaskToProductLineFrame extends JFrame 
{
    public AddTaskToProductLineFrame() 
    {
        setTitle("Add Task to Product Line");
        setSize(400,250);
        setLayout(new FlowLayout());
        JLabel lblTask=new JLabel("Task ID:");
        JTextField tfTask=new JTextField(10);
        JLabel lblProductLine=new JLabel("Product Line ID:");
        JTextField tfPL=new JTextField(10);
        JButton addBtn=new JButton("Add");
        add(lblTask); 
        add(tfTask);
        add(lblProductLine); 
        add(tfPL);
        add(addBtn);
        addBtn.addActionListener(e-> 
        {
            try 
            {
                int taskId=Integer.parseInt(tfTask.getText());
                int plId=Integer.parseInt(tfPL.getText());
                Factory.addTaskToProductLine(taskId,plId);
                dispose();
            }
            catch(ExceptionMessage eM) 
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(null,eM.getMessage());
            }
        });
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class PlayingTaskFrame extends JFrame 
{
    public PlayingTaskFrame() 
    {
        setTitle("Playing Task");
        setSize(400,200);
        setLayout(new FlowLayout());
        JLabel lblId=new JLabel("Task ID:");
        JTextField tfId=new JTextField(10);
        JButton playBtn=new JButton("Play");
        add(lblId);
        add(tfId); 
        add(playBtn);
        playBtn.addActionListener(e-> 
        {
            try 
            {
                int id=Integer.parseInt(tfId.getText());
                Factory.playingTask(id);
                dispose();
            } 
            catch(ExceptionMessage eM) 
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(null,eM.getMessage());
            }
        });
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class ReserveItemFrame extends JFrame
{
    public ReserveItemFrame()
    {
        setTitle("Reserve Item");
        setSize(400,220);
        setLayout(new GridLayout(3,2,10,10));
        ((JComponent)getContentPane()).setBorder(new EmptyBorder(15,15,15,15));
        JLabel lblItemId=new JLabel("Item ID:");
        JTextField tfItemId=new JTextField();
        JLabel lblTaskId=new JLabel("Task ID:");
        JTextField tfTaskId=new JTextField();
        JButton reserveBtn=new JButton("Reserve");
        add(lblItemId);
        add(tfItemId);
        add(lblTaskId);
        add(tfTaskId);
        add(new JLabel());
        add(reserveBtn);
        reserveBtn.addActionListener(e->
        {
            try
            {
                int itemId=Integer.parseInt(tfItemId.getText());
                int taskId=Integer.parseInt(tfTaskId.getText());
                Factory.reserveItem(itemId,taskId);
                dispose();
            }
            catch (ExceptionMessage eM)
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(this,eM.getMessage());
            }
        });
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class ShowExistedItemsFrame extends JFrame 
{
    public ShowExistedItemsFrame() 
    {
        setTitle("Existed Items");
        setSize(500,400);
        setLayout(new BorderLayout());
        JTextArea ta=new JTextArea();
        ta.setEditable(false);
        add(new JScrollPane(ta),BorderLayout.CENTER);
        String result=Factory.showExistedItemsInFactory();
        ta.setText(result);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class ShowAllProductsFrame extends JFrame 
{
    public ShowAllProductsFrame() 
    {
        setTitle("All Products");
        setSize(500,400);
        setLayout(new BorderLayout());
        JTextArea ta=new JTextArea();
        ta.setEditable(false);
        add(new JScrollPane(ta),BorderLayout.CENTER);
        String result=Factory.showAllProductsInFactory();
        ta.setText(result);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class ShowFinishedProductsFrame extends JFrame 
{
    public ShowFinishedProductsFrame() 
    {
        setTitle("Finished Products");
        setSize(500,400);
        setLayout(new BorderLayout());
        JTextArea ta=new JTextArea();
        ta.setEditable(false);
        add(new JScrollPane(ta),BorderLayout.CENTER);
        String result=Factory.showFinishedProductsAndTheirQuantities();
        ta.setText(result);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class ShowAllTasksFrame extends JFrame 
{
    public ShowAllTasksFrame()
    {
        setTitle("All Tasks");
        setSize(500,400);
        setLayout(new BorderLayout());
        JTextArea ta=new JTextArea();
        ta.setEditable(false);
        add(new JScrollPane(ta),BorderLayout.CENTER);
        String result=Factory.showAllTasks();
        ta.setText(result);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class ShowAllProductLinesFrame extends JFrame 
{
    public ShowAllProductLinesFrame()
    {
        setTitle("All Product Lines");
        setSize(500,400);
        setLayout(new BorderLayout());
        JTextArea ta=new JTextArea();
        ta.setEditable(false);
        add(new JScrollPane(ta),BorderLayout.CENTER);
        String result=Factory.showAllProductLines();
        ta.setText(result);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class ShowReservedItemsFrame extends JFrame 
{
    public ShowReservedItemsFrame() 
    {
        setTitle("Reserved Items");
        setSize(500,400);
        setLayout(new BorderLayout());
        JTextArea ta=new JTextArea();
        ta.setEditable(false);
        add(new JScrollPane(ta),BorderLayout.CENTER);
        String result=Factory.showReservedItems();
        ta.setText(result);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class ShowTasksForSpecificProductLineFrame extends JFrame 
{
    public ShowTasksForSpecificProductLineFrame() 
    {
        setTitle("Tasks for Specific Product Line");
        setSize(500,400);
        setLayout(new BorderLayout());
        JPanel inputPanel=new JPanel(new FlowLayout());
        JLabel lblId=new JLabel("Product Line ID:");
        JTextField tfId=new JTextField(10);
        JButton showBtn=new JButton("Show");
        inputPanel.add(lblId); 
        inputPanel.add(tfId);
        inputPanel.add(showBtn);
        JTextArea ta=new JTextArea();
        ta.setEditable(false);
        add(inputPanel,BorderLayout.NORTH);
        add(new JScrollPane(ta),BorderLayout.CENTER);
        showBtn.addActionListener(e->
        {
            try 
            {
                int id=Integer.parseInt(tfId.getText());
                String result=Factory.showTasksforSpecificProductLine(id);
                ta.setText(result);
            } 
            catch(ExceptionMessage eM) 
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(null,eM.getMessage());
            }
        });
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class ShowTasksForSpecificProductFrame extends JFrame 
{
    public ShowTasksForSpecificProductFrame() 
    {
        setTitle("Tasks for Specific Product");
        setSize(500,400);
        setLayout(new BorderLayout());
        JPanel inputPanel=new JPanel(new FlowLayout());
        JLabel lblId=new JLabel("Product ID:");
        JTextField tfId=new JTextField(10);
        JButton showBtn=new JButton("Show");
        inputPanel.add(lblId); 
        inputPanel.add(tfId); 
        inputPanel.add(showBtn);
        JTextArea ta=new JTextArea();
        ta.setEditable(false);
        add(inputPanel,BorderLayout.NORTH);
        add(new JScrollPane(ta),BorderLayout.CENTER);
        showBtn.addActionListener(e-> 
        {
            try 
            {
                int id=Integer.parseInt(tfId.getText());
                String result=Factory.showTasksforProduct(id);
                ta.setText(result);
            }
            catch(ExceptionMessage eM) 
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(null,eM.getMessage());
            }
        });
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class ShowProductLinesForSpecificTasksFrame extends JFrame 
{
    public ShowProductLinesForSpecificTasksFrame() 
    {
        setTitle("Product Lines for Specific Tasks");
        setSize(550,400);
        setLayout(new BorderLayout(10,10));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel inputPanel=new JPanel(new GridBagLayout());
        inputPanel.setBorder(new EmptyBorder(10,10,10,10));
        GridBagConstraints gbc=new GridBagConstraints();
        gbc.insets=new Insets(5,5,5,5);
        gbc.fill=GridBagConstraints.HORIZONTAL;
        gbc.gridx=0;
        gbc.gridy=0;
        JLabel lblProduct=new JLabel("Product ID:");
        JTextField tfProduct=new JTextField(10);
        inputPanel.add(lblProduct,gbc);
        gbc.gridx=1;
        inputPanel.add(tfProduct,gbc);
        gbc.gridx=0;
        gbc.gridy++;
        JLabel lblTasks=new JLabel("Task IDs (comma separated):");
        JTextField tfTasks=new JTextField(20);
        inputPanel.add(lblTasks,gbc);
        gbc.gridx=1;
        inputPanel.add(tfTasks,gbc);
        gbc.gridx=0;
        gbc.gridy++;
        gbc.gridwidth=2;
        JButton showBtn=new JButton("Show");
        inputPanel.add(showBtn,gbc);
        JTextArea ta=new JTextArea();
        ta.setEditable(false);
        JScrollPane scrollPane=new JScrollPane(ta);
        add(inputPanel,BorderLayout.NORTH);
        add(scrollPane,BorderLayout.CENTER);
        showBtn.addActionListener(e->
        {
            try 
            {
                int productId=Integer.parseInt(tfProduct.getText());
                String ids[]=tfTasks.getText().split(",");
                List<Integer>taskIds=new ArrayList<>();
                for(String s:ids) 
                {taskIds.add(Integer.parseInt(s.trim()));}
                String result=Factory.showProductLinesThatExcutedSpecificTasksForSpecificProduct(productId,taskIds);
                ta.setText(result);
            }
            catch(ExceptionMessage eM)
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(this,eM.getMessage());
            }
        });
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class ShowFinishedProductsForProductLineFrame extends JFrame 
{
    public ShowFinishedProductsForProductLineFrame() 
    {
        setTitle("Finished Products for Product Line");
        setSize(500,400);
        setLayout(new BorderLayout());
        JPanel inputPanel=new JPanel(new FlowLayout());
        JLabel lblId=new JLabel("Product Line ID:");
        JTextField tfId=new JTextField(10);
        JButton showBtn=new JButton("Show");
        inputPanel.add(lblId); 
        inputPanel.add(tfId); 
        inputPanel.add(showBtn);
        JTextArea ta=new JTextArea();
        ta.setEditable(false);
        add(inputPanel,BorderLayout.NORTH);
        add(new JScrollPane(ta),BorderLayout.CENTER);
        showBtn.addActionListener(e->
        {
            try 
            {
                int id=Integer.parseInt(tfId.getText());
                String result=Factory.showFinishedProductsForSpecificProductLine(id);
                ta.setText(result);
            } 
            catch(ExceptionMessage eM) 
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(null,eM.getMessage());
            }
        });
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class ShowFinishedProductsForAllProductLinesFrame extends JFrame 
{
    public ShowFinishedProductsForAllProductLinesFrame() 
    {
        setTitle("Finished Products for All Product Lines");
        setSize(500,400);
        setLayout(new BorderLayout());
        JTextArea ta=new JTextArea();
        ta.setEditable(false);
        add(new JScrollPane(ta),BorderLayout.CENTER);
        String result=Factory.showFinishedProductsForAllProductLines();
        ta.setText(result);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class ShowMostRequiredProductFrame extends JFrame 
{
    public ShowMostRequiredProductFrame() 
    {
        setTitle("Most Required Product");
        setSize(500, 400);
        setLayout(new BorderLayout(5,5));
        JPanel inputPanel=new JPanel();
        inputPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc=new GridBagConstraints();
        gbc.insets=new Insets(5,5,5,5);
        gbc.fill=GridBagConstraints.HORIZONTAL;
        gbc.gridx=0;
        gbc.gridy=0;
        JLabel lblStartDate=new JLabel("Start Date:");
        inputPanel.add(lblStartDate,gbc);
        gbc.gridy++;
        JLabel lblStartDateY=new JLabel("Year:");
        JTextField tfStartDateY=new JTextField(5);
        inputPanel.add(lblStartDateY,gbc);
        gbc.gridx=1;
        inputPanel.add(tfStartDateY,gbc);
        gbc.gridx=0;
        gbc.gridy++;
        JLabel lblStartDateM=new JLabel("Month:");
        JTextField tfStartDateM=new JTextField(5);
        inputPanel.add(lblStartDateM,gbc);
        gbc.gridx=1;
        inputPanel.add(tfStartDateM,gbc);
        gbc.gridx=0;
        gbc.gridy++;
        JLabel lblStartDateD=new JLabel("Day:");
        JTextField tfStartDateD=new JTextField(5);
        inputPanel.add(lblStartDateD,gbc);
        gbc.gridx=1;
        inputPanel.add(tfStartDateD,gbc);
        gbc.gridx=0;
        gbc.gridy++;
        JLabel lblDeliveryDate=new JLabel("End Date:");
        inputPanel.add(lblDeliveryDate,gbc);
        gbc.gridy++;
        JLabel lblDeliveryDateY=new JLabel("Year:");
        JTextField tfDeliveryDateY=new JTextField(5);
        inputPanel.add(lblDeliveryDateY,gbc);
        gbc.gridx=1;
        inputPanel.add(tfDeliveryDateY,gbc);
        gbc.gridx=0;
        gbc.gridy++;
        JLabel lblDeliveryDateM=new JLabel("Month:");
        JTextField tfDeliveryDateM=new JTextField(5);
        inputPanel.add(lblDeliveryDateM,gbc);
        gbc.gridx=1;
        inputPanel.add(tfDeliveryDateM,gbc);
        gbc.gridx=0;
        gbc.gridy++;
        JLabel lblDeliveryDateD=new JLabel("Day:");
        JTextField tfDeliveryDateD=new JTextField(5);
        inputPanel.add(lblDeliveryDateD,gbc);
        gbc.gridx=1;
        inputPanel.add(tfDeliveryDateD,gbc);
        gbc.gridx=0;
        gbc.gridy++;
        gbc.gridwidth=2;
        JButton showBtn=new JButton("Show");
        inputPanel.add(showBtn,gbc);
        JTextArea ta=new JTextArea();
        ta.setEditable(false);
        add(inputPanel,BorderLayout.NORTH);
        add(new JScrollPane(ta),BorderLayout.CENTER);
        showBtn.addActionListener(e->
        {
            try 
            {
                String result=Factory.showMostRequiredProductInSpecificPeriod(Integer.parseInt(tfStartDateY.getText()),Integer.parseInt(tfStartDateM.getText()),Integer.parseInt(tfStartDateD.getText()),Integer.parseInt(tfDeliveryDateY.getText()),Integer.parseInt(tfDeliveryDateM.getText()),Integer.parseInt(tfDeliveryDateD.getText()));
                ta.setText(result);
            } 
            catch(ExceptionMessage eM) 
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(null,eM.getMessage());
            }
        });
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class FindItemByIdFrame extends JFrame 
{
    public FindItemByIdFrame() 
    {
        setTitle("Find Item by ID");
        setSize(500,400);
        setLayout(new BorderLayout());
        JPanel inputPanel=new JPanel(new FlowLayout());
        JLabel lblId=new JLabel("Item ID:");
        JTextField tfId=new JTextField(10);
        JButton findBtn=new JButton("Find");
        inputPanel.add(lblId); 
        inputPanel.add(tfId);
        inputPanel.add(findBtn);
        JTextArea ta=new JTextArea();
        ta.setEditable(false);
        add(inputPanel,BorderLayout.NORTH);
        add(new JScrollPane(ta),BorderLayout.CENTER);
        findBtn.addActionListener(e-> 
        {
            try 
            {
                int id=Integer.parseInt(tfId.getText());
                String result=Factory.findItemById(id);
                ta.setText(result);
            }
            catch(ExceptionMessage eM) 
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(null,eM.getMessage());
            }
        });
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class FindProductByIdFrame extends JFrame 
{
    public FindProductByIdFrame() 
    {
        setTitle("Find Product by ID");
        setSize(500,400);
        setLayout(new BorderLayout());
        JPanel inputPanel=new JPanel(new FlowLayout());
        JLabel lblId=new JLabel("Product ID:");
        JTextField tfId=new JTextField(10);
        JButton findBtn=new JButton("Find");
        inputPanel.add(lblId);
        inputPanel.add(tfId); 
        inputPanel.add(findBtn);
        JTextArea ta=new JTextArea();
        ta.setEditable(false);
        add(inputPanel,BorderLayout.NORTH);
        add(new JScrollPane(ta),BorderLayout.CENTER);
        findBtn.addActionListener(e-> 
        {
            try 
            {
                int id=Integer.parseInt(tfId.getText());
                String result=Factory.findProductById(id);
                ta.setText(result);
            } 
            catch(ExceptionMessage eM) 
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(null,eM.getMessage());
            }
        });
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class FindProductLineByIdFrame extends JFrame 
{
    public FindProductLineByIdFrame() 
    {
        setTitle("Find Product Line by ID");
        setSize(500,400);
        setLayout(new BorderLayout());
        JPanel inputPanel=new JPanel(new FlowLayout());
        JLabel lblId=new JLabel("Product Line ID:");
        JTextField tfId=new JTextField(10);
        JButton findBtn=new JButton("Find");
        inputPanel.add(lblId);
        inputPanel.add(tfId); 
        inputPanel.add(findBtn);
        JTextArea ta=new JTextArea();
        ta.setEditable(false);
        add(inputPanel,BorderLayout.NORTH);
        add(new JScrollPane(ta),BorderLayout.CENTER);
        findBtn.addActionListener(e-> 
        {
            try 
            {
                int id=Integer.parseInt(tfId.getText());
                String result=Factory.findProductlineById(id);
                ta.setText(result);
            } 
            catch(ExceptionMessage eM) 
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(null,eM.getMessage());
            }
        });
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class FindTaskByIdFrame extends JFrame 
{
    public FindTaskByIdFrame() 
    {
        setTitle("Find Task by ID");
        setSize(500,400);
        setLayout(new BorderLayout());
        JPanel inputPanel=new JPanel(new FlowLayout());
        JLabel lblId=new JLabel("Task ID:");
        JTextField tfId=new JTextField(10);
        JButton findBtn=new JButton("Find");
        inputPanel.add(lblId); 
        inputPanel.add(tfId); 
        inputPanel.add(findBtn);
        JTextArea ta=new JTextArea();
        ta.setEditable(false);
        add(inputPanel,BorderLayout.NORTH);
        add(new JScrollPane(ta),BorderLayout.CENTER);
        findBtn.addActionListener(e-> 
        {
            try 
            {
                int id=Integer.parseInt(tfId.getText());
                String result=Factory.findTaskById(id);
                ta.setText(result);
            } 
            catch(ExceptionMessage eM) 
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(null,eM.getMessage());
            }
        });
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class TasksClassificationFrame extends JFrame 
{
    public TasksClassificationFrame() 
    {
        setTitle("Tasks Classification");
        setSize(500,400);
        setLayout(new BorderLayout());
        JTextArea ta=new JTextArea();
        ta.setEditable(false);
        add(new JScrollPane(ta),BorderLayout.CENTER);
        String result=Factory.tasksClassification();
        ta.setText(result);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
}