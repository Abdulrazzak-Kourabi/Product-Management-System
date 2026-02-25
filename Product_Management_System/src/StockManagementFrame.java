
import javax.swing.*;
import java.awt.*;
import java.util.*;
import javax.swing.border.EmptyBorder;
public class StockManagementFrame extends JFrame 
{
    public StockManagementFrame() 
    {
        Dimension screenSize=Toolkit.getDefaultToolkit().getScreenSize();
        setTitle("Stock Management");
        setSize(screenSize.width,screenSize.height);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel=new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(50,300,50,300));
        JButton btn6=new JButton("6 add an item");
        JButton btn7=new JButton("7 add a product");
        JButton btn8=new JButton("8 modify an item");
        JButton btn9=new JButton("9 remove an item");
        JButton btn10=new JButton("10 remove a product from factory");
        JButton btn11=new JButton("11 show existed items");
        JButton btn12=new JButton("12 show reserved items");
        JButton btn13=new JButton("13 show all products");
        JButton btn14=new JButton("14 show all product lines");
        JButton btn15=new JButton("15 find an item by id");
        JButton btn16=new JButton("16 find a product by id");
        JButton btn17=new JButton("17 find a product line by id");
        JButton btn18=new JButton("18 find a task by id");
        JButton btn19=new JButton("19 find item by name");
        JButton btn20=new JButton("20 find items by category");
        JButton btn21=new JButton("21 items classification");
        JButton btn22=new JButton("22 save stock to text file");
        JButton back=new JButton("Back");
        JButton buttons[]={btn6,btn7,btn8,btn9,btn10,btn11,btn12,btn13,btn14,btn15,btn16,btn17,btn18,btn19,btn20,btn21,btn22,back
        };
        for(JButton b:buttons) 
        {
            b.setMaximumSize(new Dimension(450,50));
            b.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(b);
            panel.add(Box.createRigidArea(new Dimension(0,10)));
        }
        add(panel);
        setLocationRelativeTo(null);
        setVisible(true);
        btn6.addActionListener(e->new AddItemFrame());
        btn7.addActionListener(e->new AddProductFrame());
        btn8.addActionListener(e->new ModifyItemFrame());
        btn9.addActionListener(e->new RemoveItemFrame());
        btn10.addActionListener(e->new RemoveProductFrame());
        btn11.addActionListener(e->new ShowExistedItems());
        btn12.addActionListener(e->new ShowReservedItems());
        btn13.addActionListener(e->new ShowAllProducts());
        btn14.addActionListener(e->new ShowAllProductLines());
        btn15.addActionListener(e->new FindItemByIdFrame());
        btn16.addActionListener(e->new FindProductByIdFrame());
        btn17.addActionListener(e->new FindProductLineByIdFrame());
        btn18.addActionListener(e->new FindTaskByIdFrame());
        btn19.addActionListener(e->new FindItemByNameFrame());
        btn20.addActionListener(e->new FindItemsByCategoryFrame());
        btn21.addActionListener(e->new ItemsClassificationFrame());
        btn22.addActionListener(e->new SaveInventoryFrame());
        back.addActionListener(e->{dispose(); 
        new SupervisorFrame();});
    }
class AddItemFrame extends JFrame 
{
    public AddItemFrame() 
    {
        setTitle("Add Item");
        setSize(400,320);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel=new JPanel();
        panel.setLayout(new GridLayout(7,2,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        JTextField id=new JTextField();
        JTextField name=new JTextField();
        JTextField cat=new JTextField();
        JTextField price=new JTextField();
        JTextField qty=new JTextField();
        JTextField min=new JTextField();
        JButton btn=new JButton("Add");
        panel.add(new JLabel("ID"));
        panel.add(id);
        panel.add(new JLabel("Name")); 
        panel.add(name);
        panel.add(new JLabel("Category"));
        panel.add(cat);
        panel.add(new JLabel("Price"));  
        panel.add(price);
        panel.add(new JLabel("Quantity"));
        panel.add(qty);
        panel.add(new JLabel("Min Allowed"));
        panel.add(min);
        panel.add(new JLabel());              
        panel.add(btn);
        btn.addActionListener(e-> 
        {
            try
            {
                Factory.addItemToFactory(new Item(Integer.parseInt(id.getText()),name.getText(),cat.getText(),Integer.parseInt(price.getText()),Integer.parseInt(qty.getText()),Integer.parseInt(min.getText())));
                dispose();
            } 
            catch (ExceptionMessage eM) 
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(null,eM.getMessage());
            }
        });
        add(panel);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class AddProductFrame extends JFrame
{
    private HashMap<Item,Integer>itemsMap=new HashMap<>();
    public AddProductFrame()
    {
        setTitle("Add Product");
        setSize(450,350);
        setLayout(null);
        JLabel lblPid=new JLabel("Product ID:");
        JTextField tfPid=new JTextField();
        JLabel lblName=new JLabel("Product Name:");
        JTextField tfName=new JTextField();
        JLabel lblItemId=new JLabel("Item ID:");
        JTextField tfItemId=new JTextField();
        JLabel lblQty=new JLabel("Required Quantity:");
        JTextField tfQty=new JTextField();
        JButton btnAddItem=new JButton("Add Item To Product");
        JButton btnAddProduct=new JButton("Add Product");
        lblPid.setBounds(20,20,150,25);
        tfPid.setBounds(180,20,200,25);
        lblName.setBounds(20,60,150,25);
        tfName.setBounds(180,60,200,25);
        lblItemId.setBounds(20,110,150,25);
        tfItemId.setBounds(180,110,200,25);
        lblQty.setBounds(20,150,150,25);
        tfQty.setBounds(180,150,200,25);
        btnAddItem.setBounds(120,190,200,30);
        btnAddProduct.setBounds(120,240,200,30);
        add(lblPid);
        add(tfPid);
        add(lblName);
        add(tfName);
        add(lblItemId);
        add(tfItemId);
        add(lblQty);
        add(tfQty);
        add(btnAddItem);
        add(btnAddProduct);
        btnAddItem.addActionListener(e->
        {
            int itemId=Integer.parseInt(tfItemId.getText());
            int qty=Integer.parseInt(tfQty.getText());
            if(itemId<=0)
            {JOptionPane.showMessageDialog(null,"item id must be positive.");}
            if(Factory.returnItemById(itemId)==null)
            {JOptionPane.showMessageDialog(null,"this item is not not found.");}
            if(qty<=0)
            {JOptionPane.showMessageDialog(null,"quantity must be positive.");}
            else
            {
                Item item=Factory.returnItemById(itemId);
                itemsMap.put(item,qty);
                tfItemId.setText("");
                tfQty.setText("");
                JOptionPane.showMessageDialog(null,"done.");
            }
        });
        btnAddProduct.addActionListener(e->
        {
            try
            {
                int id=Integer.parseInt(tfPid.getText());
                String name=tfName.getText();
                Product product=new Product(id,name,itemsMap);
                Factory.addProductToFactory(product);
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
class ModifyItemFrame extends JFrame 
{
    public ModifyItemFrame() 
    {
        setTitle("Modify Item");
        setSize(450,350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel=new JPanel();
        panel.setLayout(new GridLayout(7,2,10,10));
        panel.setBorder(new EmptyBorder(20,25,20,25));
        JTextField oldId=new JTextField();
        JTextField newId=new JTextField();
        JTextField name=new JTextField();
        JTextField cat=new JTextField();
        JTextField price=new JTextField();
        JTextField qty=new JTextField();
        JTextField min=new JTextField();
        JButton btn=new JButton("Modify");
        panel.add(new JLabel("Old ID"));
        panel.add(oldId);
        panel.add(new JLabel("New ID"));
        panel.add(newId);
        panel.add(new JLabel("Name"));
        panel.add(name);
        panel.add(new JLabel("Category"));
        panel.add(cat);
        panel.add(new JLabel("Price"));
        panel.add(price);
        panel.add(new JLabel("Quantity"));
        panel.add(qty);
        panel.add(new JLabel("Min Allowed"));
        panel.add(min);
        add(panel,BorderLayout.CENTER);
        add(btn,BorderLayout.SOUTH);
        btn.addActionListener(e-> 
        {
            try 
            {
                Factory.modifyingItemInFactory(Integer.parseInt(oldId.getText()),Integer.parseInt(newId.getText()),name.getText(),cat.getText(),Integer.parseInt(price.getText()),Integer.parseInt(qty.getText()),Integer.parseInt(min.getText()));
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
class RemoveItemFrame extends JFrame 
{
    public RemoveItemFrame() 
    {
        setTitle("Remove Item");
        setSize(300,150);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel=new JPanel(new GridLayout(2,2,10,10));
        panel.setBorder(new EmptyBorder(15,15,15,15));
        JLabel lblId=new JLabel("Enter Item ID:");
        JTextField txtId=new JTextField();
        JButton btnRemove=new JButton("Remove");
        panel.add(lblId);
        panel.add(txtId);
        panel.add(new JLabel());
        panel.add(btnRemove);
        add(panel);
        btnRemove.addActionListener(e-> 
        {
            try
            {
                int id=Integer.parseInt(txtId.getText());
                Factory.removeItemFromFactory(id);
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
class RemoveProductFrame extends JFrame 
{
    public RemoveProductFrame() 
    {
        setTitle("Remove Product");
        setSize(300,150);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel=new JPanel(new GridLayout(2,2,10,10));
        panel.setBorder(new EmptyBorder(15,15,15,15));
        JLabel lblId=new JLabel("Enter Product ID:");
        JTextField txtId=new JTextField();
        JButton btnRemove=new JButton("Remove");
        panel.add(lblId);
        panel.add(txtId);
        panel.add(new JLabel());
        panel.add(btnRemove);
        add(panel);
        btnRemove.addActionListener(e-> 
        {
            try 
            {
                int id=Integer.parseInt(txtId.getText());
                Factory.removeProductFromFactory(id);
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
class ShowExistedItems extends JFrame 
{
    public ShowExistedItems() 
    {
        setTitle("Existed Items");
        setSize(500,400);
        JTextArea textArea=new JTextArea();
        textArea.setText(Factory.showExistedItemsInFactory());
        textArea.setEditable(false);
        add(new JScrollPane(textArea));
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class ShowReservedItems extends JFrame 
{
    public ShowReservedItems() 
    {
        setTitle("Reserved Items");
        setSize(500,400);
        JTextArea textArea=new JTextArea();
        textArea.setText(Factory.showReservedItems());
        textArea.setEditable(false);
        add(new JScrollPane(textArea));
        setLocationRelativeTo(null);
        setVisible(true);
    }
}  
class ShowAllProducts extends JFrame 
{
    public ShowAllProducts()
    {
        setTitle("All Products");
        setSize(500,400);
        JTextArea textArea=new JTextArea();
        textArea.setText(Factory.showAllProductsInFactory());
        textArea.setEditable(false);
        add(new JScrollPane(textArea));
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class ShowAllProductLines extends JFrame 
{
    public ShowAllProductLines() 
    {
        setTitle("All Product Lines");
        setSize(500,400);
        JTextArea textArea=new JTextArea();
        textArea.setText(Factory.showAllProductLines());
        textArea.setEditable(false);
        add(new JScrollPane(textArea));
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class FindItemByIdFrame extends JFrame 
{
    public FindItemByIdFrame() 
    {
        setTitle("Find Item by ID");
        setSize(400,300);
        setLayout(new BorderLayout());
        JPanel inputPanel=new JPanel();
        JTextField idField=new JTextField(10);
        JButton btn=new JButton("Find");
        inputPanel.add(new JLabel("Item ID:"));
        inputPanel.add(idField);
        inputPanel.add(btn);
        JTextArea textArea=new JTextArea();
        textArea.setEditable(false);
        add(inputPanel,BorderLayout.NORTH);
        add(new JScrollPane(textArea),BorderLayout.CENTER);
        btn.addActionListener(e-> 
        {
            try 
            {
                int id=Integer.parseInt(idField.getText());
                textArea.setText(Factory.findItemById(id));
            } 
            catch(ExceptionMessage eM) 
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(null, eM.getMessage());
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
        setSize(400,300);
        setLayout(new BorderLayout());
        JPanel inputPanel=new JPanel();
        JTextField idField=new JTextField(10);
        JButton btn=new JButton("Find");
        inputPanel.add(new JLabel("Product ID:"));
        inputPanel.add(idField);
        inputPanel.add(btn);
        JTextArea textArea=new JTextArea();
        textArea.setEditable(false);
        add(inputPanel,BorderLayout.NORTH);
        add(new JScrollPane(textArea),BorderLayout.CENTER);
        btn.addActionListener(e->
        {
            try 
            {
                int id=Integer.parseInt(idField.getText());
                textArea.setText(Factory.findProductById(id));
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
        setSize(400,300);
        setLayout(new BorderLayout());
        JPanel inputPanel=new JPanel();
        JTextField idField=new JTextField(10);
        JButton btn=new JButton("Find");
        inputPanel.add(new JLabel("Product Line ID:"));
        inputPanel.add(idField);
        inputPanel.add(btn);
        JTextArea textArea=new JTextArea();
        textArea.setEditable(false);
        add(inputPanel,BorderLayout.NORTH);
        add(new JScrollPane(textArea),BorderLayout.CENTER);
        btn.addActionListener(e-> 
        {
            try 
            {
                int id=Integer.parseInt(idField.getText());
                textArea.setText(Factory.findProductlineById(id));
            } 
            catch(ExceptionMessage eM) 
            {
                ErrorLogger.log(eM.getMessage());
                JOptionPane.showMessageDialog(null, eM.getMessage());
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
        setSize(400,300);
        setLayout(new BorderLayout());
        JPanel inputPanel=new JPanel();
        JTextField idField=new JTextField(10);
        JButton btn=new JButton("Find");
        inputPanel.add(new JLabel("Task ID:"));
        inputPanel.add(idField);
        inputPanel.add(btn);
        JTextArea textArea=new JTextArea();
        textArea.setEditable(false);
        add(inputPanel,BorderLayout.NORTH);
        add(new JScrollPane(textArea),BorderLayout.CENTER);
        btn.addActionListener(e->
        {
            try 
            {
                int id=Integer.parseInt(idField.getText());
                textArea.setText(Factory.findTaskById(id));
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
class FindItemByNameFrame extends JFrame 
{
    public FindItemByNameFrame() 
    {
        setTitle("Find Item by Name");
        setSize(400,300);
        setLayout(new BorderLayout());
        JPanel inputPanel=new JPanel();
        JTextField nameField=new JTextField(15);
        JButton btn=new JButton("Find");
        inputPanel.add(new JLabel("Item Name:"));
        inputPanel.add(nameField);
        inputPanel.add(btn);
        JTextArea textArea=new JTextArea();
        textArea.setEditable(false);
        add(inputPanel,BorderLayout.NORTH);
        add(new JScrollPane(textArea),BorderLayout.CENTER);
        btn.addActionListener(e->
        {
            try 
            {textArea.setText(Factory.searchItemByName(nameField.getText()));} 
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
class FindItemsByCategoryFrame extends JFrame 
{
    public FindItemsByCategoryFrame() 
    {
        setTitle("Find Items by Category");
        setSize(400,300);
        setLayout(new BorderLayout());
        JPanel inputPanel=new JPanel();
        JTextField categoryField=new JTextField(15);
        JButton btn=new JButton("Find");
        inputPanel.add(new JLabel("Category:"));
        inputPanel.add(categoryField);
        inputPanel.add(btn);
        JTextArea textArea=new JTextArea();
        textArea.setEditable(false);
        add(inputPanel,BorderLayout.NORTH);
        add(new JScrollPane(textArea),BorderLayout.CENTER);
        btn.addActionListener(e-> 
        {
            try 
            {textArea.setText(Factory.searchItemsByCategory(categoryField.getText()));}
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
class ItemsClassificationFrame extends JFrame 
{
    public ItemsClassificationFrame() 
    {
        setTitle("Items Classification");
        setSize(500,400);
        JTextArea textArea=new JTextArea();
        textArea.setText(Factory.ItemsClassification());
        textArea.setEditable(false);
        add(new JScrollPane(textArea));
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class SaveInventoryFrame extends JFrame
{
    public SaveInventoryFrame()
    {
        setTitle("Save Inventory State");
        setSize(500,200);
        setLayout(new BorderLayout(10,10));
        JPanel inputPanel=new JPanel(new GridLayout(2,1,10,10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        JLabel lblFile=new JLabel("Enter file path and name:");
        JTextField tfFile=new JTextField();
        inputPanel.add(lblFile);
        inputPanel.add(tfFile);
        JPanel btnPanel=new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));
        JButton saveBtn=new JButton("Save Inventory");
        btnPanel.add(saveBtn);
        add(inputPanel,BorderLayout.CENTER);
        add(btnPanel,BorderLayout.SOUTH);
        saveBtn.addActionListener(e->
        {
            try
            {
                String fileName=tfFile.getText();
                Factory.saveInventoryToFile(fileName);
                dispose();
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
}