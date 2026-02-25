
public class Item
{
    //---attributes---
    private int id;
    private String name;
    private String category;
    //price for one item
    private double price;
    private int availableQuantity;
    private int minAllowed;
    //---constructor with Exception handling---
    public Item(int id,String name,String category,double price,int availableQuantity,int minAllowed)throws ExceptionMessage
    {
        //Exception handling
        if(id<=0)
        {throw new ExceptionMessage("ID must be positive.");}
        if(name==null||name.isEmpty())
        {throw new ExceptionMessage("Name cannot be empty.");}
        if(category==null||category.isEmpty())
        {throw new ExceptionMessage("Category cannot be empty.");}
        if(price<0)
        {throw new ExceptionMessage("Price cannot be negative.");}
        if(availableQuantity<0)
        {throw new ExceptionMessage("Quantity cannot be negative.");}
        if(minAllowed<0)
        {throw new ExceptionMessage("Minimum limit cannot be negative.");}
        this.id=id;
        this.name=name;
        this.category=category;
        this.price=price;
        this.availableQuantity=availableQuantity;
        this.minAllowed=minAllowed;
    }
    //---getters---
    public int getId()
    {return id;}
    public String getName()
    {return name;}
    public String getCategory()
    {return category;}
    public double getPrice()
    {return price;}
    public int getAvailableQuantity()
    {return availableQuantity;}
    public int getMinAllowed()
    {return minAllowed;}
    //---setters---
    public void setId(int id)
    {this.id=id;}
    public void setName(String name)
    {this.name=name;}
    public void setCategory(String category)
    {this.category=category;}
    public void setPrice(double price)
    {this.price=price;}
    public void setAvailableQuantity(int availableQuantity)
    {this.availableQuantity=availableQuantity;}
    public void setMinAllowed(int minAllowed)
    {this.minAllowed=minAllowed;}
    //print the pieces of information for this item item
    public String printInfo()
    {
        StringBuilder sB=new StringBuilder();
        sB.append("id: ").append(id).append("\n");
        sB.append("name: ").append(name).append("\n");
        sB.append("category").append(category).append("\n");
        sB.append("one item price :").append(price).append("\n");
        sB.append("available quantity: ").append(availableQuantity).append("\n");
        sB.append("allowed minimum: ").append(minAllowed).append("\n");
        return sB.toString();
    }
}