
import java.awt.*;
import javax.swing.*;
public class DirectorFrame extends JFrame 
{
    public DirectorFrame() 
    {
        Dimension screenSize=Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth=screenSize.width;
        int screenHeight=screenSize.height;
        setTitle("Director Interface");
        setSize(screenWidth,screenHeight);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel=new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(50,50,50,50));
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JButton btnAddProductLine=new JButton("1 add a product line");
        JButton btnModifyProductLine=new JButton("2 modifying the status of a product line");
        JButton btnShowRate=new JButton("3 show rate of product lines performance,analysing,adding comments");
        JButton btnShowAll=new JButton("4 show all product lines(details for each one)");
        JButton btnFindById=new JButton("5 find a product Line by id.");
        JButton btnBack=new JButton("Back");
        Dimension buttonSize=new Dimension(450, 50);
        JButton[]buttons={btnAddProductLine,btnModifyProductLine,btnShowRate,btnShowAll,btnFindById,btnBack};
        for(JButton btn:buttons) 
        {
            btn.setMaximumSize(buttonSize);
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        }
        btnAddProductLine.addActionListener(e->new AddProductLineFrame());
        btnModifyProductLine.addActionListener(e->new ModifyProductLineStatusFrame());
        btnShowRate.addActionListener(e->new ShowExecutionRateFrame());
        btnShowAll.addActionListener(e->new ShowAllProductLinesFrame());
        btnFindById.addActionListener(e->new FindProductLineByIdFrame());
        btnBack.addActionListener(e-> 
        {
            new LoginFrame();
            dispose();
        });
        for(JButton btn:buttons) 
        {
            panel.add(btn);
            panel.add(Box.createRigidArea(new Dimension(0, 15)));
        }
        add(panel);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    class AddProductLineFrame extends JFrame 
    {
        JTextField idField,nameField;
        public AddProductLineFrame() 
        {
            setTitle("Add Product Line");
            setSize(400,300);
            setLayout(null);
            JLabel lblId=new JLabel("ID:");
            lblId.setBounds(20,20,100,25);
            add(lblId);
            idField=new JTextField();
            idField.setBounds(150,20,200,25);
            add(idField);
            JLabel lblName=new JLabel("Name:");
            lblName.setBounds(20,60,100,25);
            add(lblName);
            nameField=new JTextField();
            nameField.setBounds(150,60,200,25);
            add(nameField);
            JButton addBtn=new JButton("Add");
            addBtn.setBounds(50,120,120,30);
            add(addBtn);
            addBtn.addActionListener(e-> 
            {
                try 
                {
                    int id=Integer.parseInt(idField.getText());
                    String name=nameField.getText();
                    Factory.addProductLineToFactory(new ProductLine(id,name));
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
    class ModifyProductLineStatusFrame extends JFrame 
    {
        JTextField idField;
        JComboBox<ProductLine.Status>statusBox;
        public ModifyProductLineStatusFrame() 
        {
            setTitle("Modify Product Line Status");
            setSize(400,300);
            setLayout(null);
            JLabel lblId=new JLabel("Product Line ID:");
            lblId.setBounds(20,20,120,25);
            add(lblId);
            idField=new JTextField();
            idField.setBounds(150,20,200,25);
            add(idField);
            JLabel lblStatus=new JLabel("Status:");
            lblStatus.setBounds(20,60,120,25);
            add(lblStatus);
            statusBox=new JComboBox<>(ProductLine.Status.values());
            statusBox.setBounds(150,60,200,25);
            add(statusBox);
            JButton modifyBtn=new JButton("Modify");
            modifyBtn.setBounds(50,120,120,30);
            add(modifyBtn);
            modifyBtn.addActionListener(e-> 
            {
                try 
                {
                    int id=Integer.parseInt(idField.getText());
                    ProductLine.Status status=(ProductLine.Status)statusBox.getSelectedItem();
                    Factory.modifyingStatusOfSpecificProductLine(id,status);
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
    class ShowExecutionRateFrame extends JFrame
    {
        JTextArea area;
        JTextArea notesArea;
        JTextField noteField;
        StringBuilder notes;
        public ShowExecutionRateFrame()
        {
            notes=new StringBuilder();
            setTitle("Execution Rate of Product Lines");
            setSize(600,520);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            JPanel mainPanel=new JPanel(new BorderLayout(10,10));
            mainPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
            setContentPane(mainPanel);
            area=new JTextArea();
            area.setEditable(false);
            area.setLineWrap(true);
            area.setWrapStyleWord(true);
            area.setText(Factory.showExcutionRateOfProductLines());
            mainPanel.add(new JScrollPane(area),BorderLayout.CENTER);
            noteField=new JTextField();
            JButton addNoteBtn=new JButton("Add Note");
            JButton showNotesBtn=new JButton("Show Notes");
            JPanel inputPanel=new JPanel(new BorderLayout(5,5));
            inputPanel.add(new JLabel("Manager Note:"),BorderLayout.WEST);
            inputPanel.add(noteField,BorderLayout.CENTER);
            inputPanel.add(addNoteBtn,BorderLayout.EAST);
            notesArea=new JTextArea(5,40);
            notesArea.setEditable(false);
            notesArea.setLineWrap(true);
            notesArea.setWrapStyleWord(true);
            JPanel southPanel=new JPanel(new BorderLayout(5,5));
            southPanel.add(inputPanel,BorderLayout.NORTH);
            southPanel.add(showNotesBtn,BorderLayout.CENTER);
            southPanel.add(new JScrollPane(notesArea),BorderLayout.SOUTH);
            mainPanel.add(southPanel,BorderLayout.SOUTH);
            addNoteBtn.addActionListener(e->
            {
                String note=noteField.getText().trim();
                if(!note.isEmpty())
                {
                    notes.append("- ").append(note).append("\n");
                    noteField.setText("");
                }
            });
            showNotesBtn.addActionListener(e->
            {
                notesArea.setText(notes.toString());
            });
            setLocationRelativeTo(null);
            setVisible(true);
        }
    }
    class ShowAllProductLinesFrame extends JFrame 
    {
        JTextArea area;
        public ShowAllProductLinesFrame() 
        {
            setTitle("All Product Lines");
            setSize(500,400);
            setLayout(new BorderLayout());
            area=new JTextArea(20,40);
            area.setEditable(false);
            area.setText(Factory.showAllProductLines());
            add(new JScrollPane(area),BorderLayout.CENTER);
            setLocationRelativeTo(null);
            setVisible(true);
        }
    }
    class FindProductLineByIdFrame extends JFrame 
    {
        JTextField idField;
        JTextArea area;
        public FindProductLineByIdFrame() 
        {
            setTitle("Find Product Line By ID");
            setSize(500,400);
            setLayout(null);
            JLabel lblId=new JLabel("Product Line ID:");
            lblId.setBounds(20,20,120,25);
            add(lblId);
            idField=new JTextField();
            idField.setBounds(150,20,200,25);
            add(idField);
            JButton findBtn=new JButton("Find");
            findBtn.setBounds(50,60,120,30);
            add(findBtn);
            area=new JTextArea();
            area.setEditable(false);
            area.setBounds(20,110,450,230);
            add(area);
            findBtn.addActionListener(e-> 
            {
                try 
                {
                    int id=Integer.parseInt(idField.getText());
                    area.setText(Factory.findProductlineById(id));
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

