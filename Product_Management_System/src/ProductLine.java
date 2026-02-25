
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class ProductLine
{
    //---attributes---
    private int id;
    private String name;
    private Status status;
    private List<Task>tasks;
    private HashMap<Product,Integer>finishedProductsAndTheirQuantities;
    //---constructor with Exception handling---
    public ProductLine(int id,String name)throws ExceptionMessage
    {
        //Exception handling
        if(id<=0)
        {throw new ExceptionMessage("ID must be positive.");}
        if(name==null||name.isEmpty())
        {throw new ExceptionMessage("Name cannot be empty.");}
        this.id=id;
        this.name=name;
        this.status=Status.stopped;
        this.tasks=new ArrayList<>();
        this.finishedProductsAndTheirQuantities=new HashMap<>();
    }
    //class Status
    static enum Status
    {
        active,
        stopped,
        maintenance
    }
    //---getters---
    public int getId()
    {return id;}
    public String getName()
    {return name;}
    public Status getStatus()
    {return status;}
    public List<Task> getTasks()
    {return tasks;}
    public HashMap<Product,Integer>getFinishedProductsAndTheirQuantities()
    {return finishedProductsAndTheirQuantities;}
    //---setters---
    public void setId(int id)
    {this.id=id;}
    public void setName(String name)
    {this.name=name;}
    public void setStatus(Status status)
    {this.status=status;}
    public void setTasks(List<Task>tasks)
    {this.tasks=tasks;}
    public void setFinishedProductsAndTheirQuantities(HashMap<Product,Integer>finishedProductsAndTheirQuantities)throws ExceptionMessage
    {this.finishedProductsAndTheirQuantities=finishedProductsAndTheirQuantities;}
    //print the pices if information for this productLine
    public String printInfo()
    {
        StringBuilder sB=new StringBuilder();
        sB.append("id: ").append(id).append("\n");
        sB.append("name: ").append(name).append("\n");
        sB.append("status: ").append(status).append("\n");
        if(tasks.isEmpty())
        {sB.append("no tasks for this prduct line.").append("\n");}
        else
        {
            sB.append("tasks: ").append("\n");
            for(int i=0;i<tasks.size();i++)
            {sB.append("task id: ").append(tasks.get(i).getId()).append("\n");}
        }
        if(finishedProductsAndTheirQuantities.isEmpty())
        {sB.append("no finished products yet.").append("\n");}
        else
        {
            sB.append("finished products: ").append("\n");
            for(Map.Entry<Product,Integer>entry:finishedProductsAndTheirQuantities.entrySet())
            {
                sB.append("finished product id: ").append(entry.getKey().getId()).append("\n"); 
                sB.append("quantity: ").append(entry.getValue()).append("\n");
            }
        }
        return sB.toString();
    }
}

