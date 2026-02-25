
import java.util.Date;
import java.util.Map;
import javax.swing.JOptionPane;
public class Task implements Runnable
{
    //---attributes---
    private int id;
    private Product product;
    private int desiredQuantity;
    private String agent;
    private Date startDate;
    private Date deliveryDate;
    private Status status;
    //the responsible line for this task
    private ProductLine productLine;
    //rate of excution the task
    private double rate;
    //---constructor with Exception handling---
    public Task(int id,Product product,int desiredQuantity,String agent,int startY,int startM,int startD,int deliveryY,int deliveryM,int deliveryD)throws ExceptionMessage
    {
        //Exception handling
        if(id<=0)
        {throw new ExceptionMessage("Task id must be positive.");}
        if(product==null)
        {throw new ExceptionMessage("product is not existed.");}
        if(desiredQuantity <= 0)
        {throw new ExceptionMessage("Desired quantity must be positive.");}
        if(agent==null||agent.isBlank())
        {throw new ExceptionMessage("agent name cannot be empty.");}
        if(startY<0)
        {throw new ExceptionMessage("start date year must be positive.");}
        if(startM<0)
        {throw new ExceptionMessage("start date month must be positive.");}
        if(startD<0)
        {throw new ExceptionMessage("start date day must be positive.");}
        if(deliveryY<0)
        {throw new ExceptionMessage("delivery date year must be positive.");}
        if(deliveryM<0)
        {throw new ExceptionMessage("delivery date month must be positive.");}
        if(deliveryD<0)
        {throw new ExceptionMessage("delivery date day must be positive.");}
        this.startDate=new Date(startY-1900,startM-1,startD);
        this.deliveryDate=new Date(deliveryY-1900,deliveryM-1,deliveryD);
        if(startDate.after(deliveryDate))
        {throw new ExceptionMessage("Start date must be before delivery date.");}
        this.id=id;
        this.product=product;
        this.desiredQuantity=desiredQuantity;
        this.agent=agent;
        this.status=Status.pending;
        this.rate=0.0;
        product.getItemsAndTheirRequiredQuantities();
    }
    //enum state
    static enum Status
    {
        //The task exists but has not started execution yet.
        pending,
        started,
        waiting,
        stopped,
        //The task was terminated before completion.
        canceled,
        completed
    }
    //---getters---
    public int getId()
    {return id;}
    public Product getProduct()
    {return product;}
    public int getDesiredQuantity()
    {return desiredQuantity;}
    public String getAgent()
    {return agent;}
    public Date getStartDate()
    {return startDate;}
    public Date getDeliveryDate()
    {return deliveryDate;}
    public Status getStatus()
    {return status;}
    public ProductLine getProductLine()
    {return productLine;}
    public double getRate()
    {return rate;}
    //---setters---
    public void setId(int id)
    {this.id=id;}
    public void setProduct(Product product)
    {this.product=product;}
    public void setDesiredQuantity(int desiredQuantity)
    {this.desiredQuantity=desiredQuantity;}
    public void setAgent(String agent)
    {this.agent=agent;}
    public void setStartDate(Date startDate)
    {this.startDate=startDate;}
    public void setDeliveryDate(Date deliveryDate)
    {this.deliveryDate=deliveryDate;}
    public void setStatus(Status status)
    {this.status=status;}
    public void setProductLine(ProductLine productLine)
    {this.productLine=productLine;}
    public void setRate(double rate)
    {this.rate=rate;}
    @Override
    public void run()
    {
        int i=1;
        while(status!=Status.completed)
        {
            boolean c=false;
            boolean a=false;
            boolean s=false;
            for(Map.Entry<Item,Integer>e:product.getItemsAndTheirRequiredQuantities().entrySet())
            {
                if(!(e.getKey().getAvailableQuantity()>=e.getValue()+e.getKey().getMinAllowed()))
                {a=true;}
            }
            if(a==true)
            {continue;}
            status=Status.started;
            for(;i<=desiredQuantity&&!(status==Status.canceled);i++)
            {
                for(Map.Entry<Item,Integer>item:product.getItemsAndTheirRequiredQuantities().entrySet())
                {
                    int q=item.getKey().getAvailableQuantity();
                    int qq=item.getValue();
                    if(q>=(qq+item.getKey().getMinAllowed()))
                    {
                        rate=(i*100.0)/desiredQuantity;
                        try
                        {
                            item.getKey().setAvailableQuantity(q-qq);
                            Thread.sleep(1000);
                        }
                        catch(InterruptedException ex) 
                        {}
                    }
                    /*
                    else
                    {
                        status=Status.waiting;
                        if(status==Status.waiting)
                        {c=true;}
                        JOptionPane.showMessageDialog(null,"task "+id+" is waiting for supplying items");
                    }
                    */
                    boolean v=false;
                    for(Map.Entry<Item,Integer>it:product.getItemsAndTheirRequiredQuantities().entrySet())
                    {
                        if(!(q>=(qq+it.getKey().getMinAllowed())))
                        {
                            v=true;
                            break;
                        }
                    }
                    if(v==true)
                    {
                        status=Status.waiting;
                        JOptionPane.showMessageDialog(null,"task "+id+" is waiting for supplying items (b)");
                        c=true;
                        //i++;
                        s=true;
                        break;
                    }
                }
                if(s==true)
                {break;}
            }
            //while
            if(c==true)
            {continue;}
            this.status=Status.completed;
            Factory.addFinishedProductToStock(product,desiredQuantity);
            productLine.getFinishedProductsAndTheirQuantities().put(product,desiredQuantity);
            //cancelling reserving the items after finishing exciting the task
            for(Map.Entry<Item,Integer>entry:product.getItemsAndTheirRequiredQuantities().entrySet())
            {
                boolean b=false;
                if(Factory.findReservedItem(entry.getKey()))
                {
                    Factory.reservedItems.remove(entry.getKey());
                    b=true;
                }
                if(b==true)
                {JOptionPane.showMessageDialog(null,"the reserved item "+entry.getKey().getId()+" is not reserved any more for task: "+id);}
            }
            JOptionPane.showMessageDialog(null,"task "+id+" is completed: ");
        } 
    }
    //print the pieces of information for this task
    public String printInfo()
    {
        StringBuilder sB=new StringBuilder();
        sB.append("id: ").append(id).append("\n");
        sB.append("product id: ").append(product.getId()).append("\n");
        sB.append("desired quantity: ").append(desiredQuantity).append("\n");
        sB.append("agent name: ").append(agent).append("\n");
        sB.append("start date: ").append("\n");
        sB.append("Year: ").append(startDate.getYear()).append("month").append(startDate.getMonth()).append("day: ").append(startDate.getDay()).append("\n");
        sB.append("delivery date: ").append("\n");
        sB.append("Year: ").append(startDate.getYear()).append("month").append(startDate.getMonth()).append("day: ").append(startDate.getDay()).append("\n");
        sB.append("state: ").append(status).append("\n");
        if(productLine==null)
        {sB.append("this task is not added to a product line .").append("\n");}
        else
        {sB.append("productLine id: ").append(productLine.getId()).append("\n");}
        sB.append("rate").append(rate).append("\n");
        return sB.toString();
    }
}