
import java.util.HashMap;
import java.util.Map;
public class Product
{
    //---attributes---
    private int id;
    private String name;
    //Hash Map of items and their required Quantities for the product
    //Keys is item, value is required quantity
    private HashMap<Item,Integer>itemsAndTheirRequiredQuantities=new HashMap<>();
    //---constructor with Exception handling---
    public Product(int id,String name,HashMap<Item,Integer>itemsAndTheirRequiredQuantities)throws ExceptionMessage
    {
        //Exception handling
        if(id<=0)
        {throw new ExceptionMessage("product id must be positive");}
        if(name==null||name.isBlank())
        {throw new ExceptionMessage("product name cannot be empty");}
        //must first condition come before second condition
        if(itemsAndTheirRequiredQuantities==null||itemsAndTheirRequiredQuantities.isEmpty())
        {throw new ExceptionMessage("you must determine items for this product.");}
        //Exception handling for Hash Map
        //user just will determine id
        for(Map.Entry<Item,Integer>entry:itemsAndTheirRequiredQuantities.entrySet()) 
        {
            if(entry.getValue()<=0)
            {throw new ExceptionMessage("Required quantity must be positive");}
            if(!Factory.existedItems.contains(entry.getKey()))
            {throw new ExceptionMessage("this item "+entry.getKey().getId()+" is not existed in factory.");}
        }
        this.id=id;
        this.name=name;
        this.itemsAndTheirRequiredQuantities=itemsAndTheirRequiredQuantities;
    }
    //---getters---
    public int getId()
    {return id;}
    public String getName()
    {return name;}
    public HashMap<Item,Integer>getItemsAndTheirRequiredQuantities()
    {return itemsAndTheirRequiredQuantities;}
    //---setters---
    public void setId(int id)
    {this.id=id;}
    public void setName(String name)
    {this.name=name;}
    public void setItemsAndTheirRequiredQuantities(HashMap<Item,Integer>itemsAndTheirRequiredQuantities)
    {this.itemsAndTheirRequiredQuantities=itemsAndTheirRequiredQuantities;}
    //print the pieces of information for this product
    public String printInfo()
    {
        StringBuilder sB=new StringBuilder();
        sB.append("id: ").append(id).append("\n");
        sB.append("name: ").append(name).append("\n");
        if(itemsAndTheirRequiredQuantities.isEmpty())
        {sB.append("no items determined for this product.").append("\n");}
        else
        {
            sB.append("determined items: ").append("\n");
            for(Map.Entry<Item,Integer>entry:itemsAndTheirRequiredQuantities.entrySet())
            {
                sB.append("item id: ").append(entry.getKey().getId()).append("\n");
                sB.append("required Quantity: ").append(entry.getValue()).append("\n");
            }
        }
        return sB.toString();
    }
}