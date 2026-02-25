
import java.io.*;
import java.util.*;
import javax.swing.*;
public class Factory
{
    //---attributes---
    //existed items in factory
    static List<Item>existedItems=new ArrayList<>();
    //products and their desired quantities
    static List<Product>products=new ArrayList<>();
    //all tasks in the factory
    static List<Task>tasks=new ArrayList<>();
    //product lines
    static List<ProductLine>productLines=new ArrayList<>();
    //finished products and their quantities
    static HashMap<Product,Integer>finishedProductsAndTheirQuantities=new HashMap<>();
    static HashMap<Item,Task>reservedItems=new HashMap<>();
    //(1) add a product line to the factory
    public static void addProductLineToFactory(ProductLine productLine)
    {
        //no duplication
        int idProductLine=productLine.getId();
        for(ProductLine pL:productLines)
        {
            if(pL.getId()==idProductLine)
            {
                JOptionPane.showMessageDialog(null,"this product line is existed.");
                return;
            } 
        }
        productLines.add(productLine);
        JOptionPane.showMessageDialog(null,"done.");
    }
    //(2) modifying the status of a specific product line with Exception handling
    public static void modifyingStatusOfSpecificProductLine(int idProductLine,ProductLine.Status newStatus)throws ExceptionMessage
    {
        //Exception handling
        if(idProductLine<=0)
        {throw new ExceptionMessage("id must be positive.");}
        if(newStatus==null)
        {throw new ExceptionMessage("you must determine the status.");}
        ProductLine pL=returnProductLineById(idProductLine);
        if(pL==null)
        {JOptionPane.showMessageDialog(null,"the product line is not found.");}
        else
        {
            pL.setStatus(newStatus);
            JOptionPane.showMessageDialog(null,"done.");
        }
    }
    //(3) show excution rate of product lines
    public static String showExcutionRateOfProductLines()
    {
        StringBuilder sB=new StringBuilder();
        if(productLines.isEmpty())
        {JOptionPane.showMessageDialog(null,"there is no product lines yet.");}
        else
        {
            for(ProductLine pL:productLines)
            {
                boolean b=false;
                sB.append("product line id: ").append(pL.getId()).append("\n");
                for(Task t:pL.getTasks())
                {   
                    if(t!=null)
                    {
                        b=true;
                        sB.append("task id: ").append(t.getId()).append("\n");
                        sB.append("rate: ").append(t.getRate()).append("\n");
                    }
                }
                if(b==false)
                {sB.append("there is no tasks for this product line.").append("\n");}
            }
        }
        return sB.toString();
    }
    //(4) add an item to the factory
    public static void addItemToFactory(Item item)
    {
        //no duplication
        int idItem=item.getId();
        for(Item i:existedItems)
        {
            if(i.getId()==idItem)
            {
                JOptionPane.showMessageDialog(null,"this item is existed.");
                return; 
            } 
        }
        existedItems.add(item);
        JOptionPane.showMessageDialog(null,"done.");
    }
    //(5) show the existed items in the factory
    public static String showExistedItemsInFactory()
    {
        StringBuilder sB=new StringBuilder();
        if(existedItems.isEmpty())
        {sB.append("there is no items yet.").append("\n");}
        else
        {
            for(Item e:existedItems)
            {
                sB.append("existed items: ").append("\n");
                sB.append(e.printInfo()).append("\n");
            }
        }
        return sB.toString();
    }
    //(6) modifying an item in factory with Exception handling
    public static void modifyingItemInFactory(int oldId,int newId,String newName,String newCategory,int newPrice,int newAvailableQuantity,int newMinAllowed)throws ExceptionMessage
    {
        //Exception handling
        if(oldId<=0)
        {throw new ExceptionMessage("the old id must be positive.");}
        if(newId<=0)
        {throw new ExceptionMessage("the new id must be positive.");}
        if(newName==null||newName.isEmpty())
        {throw new ExceptionMessage("the new name cannot be empty.");}
        if(newCategory==null||newCategory.isEmpty())
        {throw new ExceptionMessage("the new category cannot be empty.");}
        if(newPrice<0)
        {throw new ExceptionMessage("the new price must be positive.");}
        if(newAvailableQuantity<0)
        {throw new ExceptionMessage("the new available quantity must be positive.");}
        if(newMinAllowed<0)
        {throw new ExceptionMessage("the new minAllowed must be positive.");}
        Item oldItem=returnItemById(oldId);
        if(!existedItems.contains(oldItem))
        {JOptionPane.showMessageDialog(null,"this old item is not found.");}
        else
        {    
                oldItem.setId(newId);
                oldItem.setName(newName);
                oldItem.setCategory(newCategory);
                oldItem.setPrice(newPrice);
                oldItem.setAvailableQuantity(newAvailableQuantity);
                oldItem.setMinAllowed(newMinAllowed);
                JOptionPane.showMessageDialog(null,"done.");
        }
     }
    //(7) remove an item from the factory with Exception handling
    public static void removeItemFromFactory(int idItem)throws ExceptionMessage
    {
        //Exception handling
        if(idItem<=0)
        {throw new ExceptionMessage("ID must be positive.");}
        Item item=returnItemById(idItem);
        if(!existedItems.contains(item))
        {JOptionPane.showMessageDialog(null,"this is item is not found.");}
        else
        {
            existedItems.remove(item);
            JOptionPane.showMessageDialog(null,"done.");
        }
    }
    //(8) search an item in the factory by name with Exception handling
    public static String searchItemByName(String name)throws ExceptionMessage
    {
        StringBuilder sB=new StringBuilder();
        //Exception handling
        if(name==null||name.isEmpty())
        {throw new ExceptionMessage("Name cannot be empty.");}
        boolean b=false;
        for(Item e:existedItems)
        {
            if(e.getName().equalsIgnoreCase(name))
            {
                b=true;
                sB.append("item id: ").append(e.getId()).append("\n");
            }
        }
        if(b==false)
        {sB.append("there is no items with  that name.").append("\n");}
        return sB.toString();
    }
    //(9) search an items in the factory by category with Exception handling
    public static String searchItemsByCategory(String category)throws ExceptionMessage
    {
        StringBuilder sB=new StringBuilder();
        //Exception handling
        if(category==null||category.isEmpty())
        {throw new ExceptionMessage("Category cannot be empty.");}
        boolean b=false;
        for(Item e:existedItems)
        {
            if(e.getCategory().equalsIgnoreCase(category))
            {
                b=true;
                sB.append("item id: ").append(e.getId()).append("\n");
            }
        }
        if(b==false)
        {sB.append("there is no items with  that category.").append("\n");}
        return sB.toString();
    }
    //(10) Items Classification
    public static String ItemsClassification()
    {
        StringBuilder sB=new StringBuilder();
        sB.append("available items id: ").append("\n");
        boolean a=false;
        for(Item i:existedItems)
        {
            if(available(i))
            {
                a=true;
                sB.append(i.getId()).append("\n");
            }
        }
        if(a==false)
        {sB.append("there is no items.").append("\n");}
        sB.append("items,quantities is over: ").append("\n");
        boolean b=false;
        for(Item i:existedItems)
        {
            if(quantityIsOver(i))
            {
                b=true;
                sB.append(i.getId()).append("\n");
            }
        }
        if(b==false)
        {sB.append("there is no items.").append("\n");}
        sB.append("items,are under allowed minimum: ").append("\n");
        boolean c=false;
        for(Item i:existedItems)
        {
            if(underMinAllowed(i))
            {
                c=true;
                sB.append(i.getId()).append("\n");
            }
        }
        if(c==false)
        {sB.append("there is no items.").append("\n");}
        return sB.toString();
    }
    //(12) add a task to the factory
    public static void addTask(Task task)
    {
        //no duplication
        int idTask=task.getId();
        for(Task t:tasks)
        {
            if(t.getId()==idTask)
            {
                JOptionPane.showMessageDialog(null,"this task is existed.");
                return;
            }
        }
        tasks.add(task);
        JOptionPane.showMessageDialog(null,"done.");
    }
    //(13)cancelling a task with Exception hadling
    public static void cancelTask(int idTask)throws ExceptionMessage
    {
        //Exception hadling
        if(idTask<=0)
        {throw new ExceptionMessage("ID must be positive.");}
        Task task=returnTaskById(idTask);
        if(task==null)
        {JOptionPane.showMessageDialog(null,"this task is not found.");}
        else
        {
            task.setStatus(Task.Status.canceled);
            JOptionPane.showMessageDialog(null,"done.");
        }
    }
    //(14)show tasks for a specific ProductLine with Exception hadling
    public static String showTasksforSpecificProductLine(int idProductLine)throws ExceptionMessage
    {
        StringBuilder sB=new StringBuilder();
        //Exception hadling
        if(idProductLine<=0)
        {throw new ExceptionMessage("ID must be positive.");}
        ProductLine pL=returnProductLineById(idProductLine);
        if(pL==null)
        {JOptionPane.showMessageDialog(null,"the product line is not found.");}
        else
        {
            sB.append("tasks id: ").append("\n");
            for(Task t:pL.getTasks())
            {sB.append("task id: ").append(t.getId()).append("\n");}
        }
        return sB.toString();
    }
    //(15) show tasks for a specific Product with Exception hadling
    public static String showTasksforProduct(int idProduct)throws ExceptionMessage
    {
        StringBuilder sB=new StringBuilder();
        //Exception hadling
        if(idProduct<=0)
        {throw new ExceptionMessage("ID must be positive.");}
        Product product=returnProductById(idProduct);
        if(product==null)
        {JOptionPane.showMessageDialog(null,"this product is not found.");}
        else
        {
            sB.append("tasks id: ").append("\n");
            boolean b=false;
            for(Task task:tasks)
            {
                if(task.getProduct()==product)
                {
                    b=true;
                    sB.append(task.getId()).append("\n");
                }
            }
            if(b==false)
            {sB.append("there is no tasks for this product yet.").append("\n");}
        }
        return sB.toString();
    }
    //(16) tasks classification
     public static String tasksClassification()
    {
        StringBuilder sB=new StringBuilder();
        sB.append("tasks are being excuting: ").append("\n");
        boolean a=false;
        for(Task t:tasks)
        {
            if(t.getStatus().equals(Task.Status.started))
            {
                sB.append("id task: ").append(t.getId()).append("\n");
                a=true;
            }
        }
        if(a==false)
        {sB.append("there is no tasks are being excuting.").append("\n");}
        sB.append("completed tasks: ").append("\n");
        boolean b=false;
        for(Task t:tasks)
        {
            if(t.getStatus().equals(Task.Status.completed))
            {
                sB.append("id task: ").append(t.getId()).append("\n");
                b=true;
            }
        }
        if(b==false)
        {sB.append("therer is no completed tasks").append("\n");}
        return sB.toString();
    } 
    //(17) show product lines that excuted specific tasks for a specific product with Exception handling
    public static String showProductLinesThatExcutedSpecificTasksForSpecificProduct(int idProduct,List<Integer>idTasks)throws ExceptionMessage
    {
        StringBuilder sB=new StringBuilder();
        //Exception handling
        if(idProduct<=0)
        {throw new ExceptionMessage("product id must be positive.");}
        if(idTasks.isEmpty())
        {throw new ExceptionMessage("there no tasks provided.");}
        for(Integer iT:idTasks)
        {
            if(iT<=0)
            {throw new ExceptionMessage("task id must be positive.");}
        }
        if(returnProductById(idProduct)==null)
        {JOptionPane.showMessageDialog(null,"this product is not found.");}
        else
        {
            for(Integer id:idTasks)
            {
                Task task=returnTaskById(id);
                if(task==null)
                {
                    JOptionPane.showMessageDialog(null,"this task "+id+" is not found.");
                    continue;
                }
                if(task.getProduct().getId()!=idProduct)
                {JOptionPane.showMessageDialog(null,"this task "+id+" don't excute this product.");}
                else
                {
                    sB.append("task id: ").append(id).append("\n");
                    sB.append("product line id: ").append(task.getProductLine().getId()).append("\n");
                }
            }
        }
        return sB.toString();
    }
    //(18) show the finished products for a specific product line with Exception handling
    public static String showFinishedProductsForSpecificProductLine(int idProductLine)throws ExceptionMessage
    {
        StringBuilder sB=new StringBuilder();
        //Exception hadling
        if(idProductLine<=0)
        {throw new ExceptionMessage("ID must be positive.");}
        ProductLine pL=returnProductLineById(idProductLine);
        if(pL==null)
        {JOptionPane.showMessageDialog(null,"this product line is not found.");}
        else
        {
            if(pL.getFinishedProductsAndTheirQuantities().isEmpty())
            {sB.append("there is no finished products for this productLine ").append(idProductLine).append(" .").append("\n");}
            else
            {
                for(Map.Entry<Product,Integer>entry:pL.getFinishedProductsAndTheirQuantities().entrySet())
                {
                    sB.append("finished product id: ").append(entry.getKey().getId()).append("\n"); 
                    sB.append("quantity: ").append(entry.getValue()).append("\n");
                }
            }
        }
        return sB.toString();
    }
    //(19) show finished products for all product lines
    public static String showFinishedProductsForAllProductLines()
    {
        StringBuilder sB=new StringBuilder();
        if(productLines.isEmpty())
        {JOptionPane.showMessageDialog(null,"there is no product lines.");}
        else
        {
            for(ProductLine pL:productLines)
            {
                sB.append("product line id: ").append(pL.getId()).append("\n");
                sB.append("finished products:").append("\n");
                if(pL.getFinishedProductsAndTheirQuantities().isEmpty())
                {sB.append("there is no finished product.").append("\n");}
                else
                {
                    for(Map.Entry<Product,Integer>entry:pL.getFinishedProductsAndTheirQuantities().entrySet())
                    {
                        sB.append("finished product id: ").append(entry.getKey().getId()).append("\n"); 
                        sB.append("quantity: ").append(entry.getValue()).append("\n");
                    }
                }
            }
        }
        return sB.toString();
    }
    //(20) show the most required product in a specific period with Exception handling
    public static String showMostRequiredProductInSpecificPeriod(int startY,int startM,int startD,int deliveryY,int deliveryM,int deliveryD)throws ExceptionMessage
    {
        //Exception handling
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
        Date date1=new Date(startY-1900,startM-1,startD);
        Date date2=new Date(deliveryY-1900,deliveryM-1,deliveryD);
        StringBuilder sB=new StringBuilder();
        //Exception handling
        if(date1.after(date2))
        {throw new ExceptionMessage("the first date is after date2.");}
        if(tasks.isEmpty())
        {sB.append("there is no products are required yet.").append("\n");}
        else
        {
            List<Task>arrayTasks=new ArrayList<>();
            //keys are id product
            HashMap<Integer,Integer>arrayProducts=new HashMap<>();
            int i=0;
            boolean d=false;
            for(Task t:tasks)
            {
                if((t.getStartDate().equals(date1)||t.getStartDate().after(date1))&&(t.getStartDate().equals(date2)||t.getStartDate().before(date2)))
                {
                    d=true;
                    arrayTasks.set(i,t);
                    i++;
                }
            }
            if(d==false)
            {sB.append("no products are required at this period.").append("\n");}
            else
            {
                for(Task aT:arrayTasks)
                {
                    int x=aT.getProduct().getId();
                    int xx=aT.getDesiredQuantity();
                    if(arrayProducts.containsKey(x))
                    {
                        int qq=arrayProducts.get(x);
                        arrayProducts.put(x,xx+qq);
                        continue;
                    }
                    arrayProducts.put(x,xx);
                }
                int count=0;
                int a=0;
                for(Map.Entry<Integer,Integer>entry:arrayProducts.entrySet())
                {
                    if(count++==0)
                    {a=entry.getValue();}
                    if(entry.getValue()>a)
                    {a=entry.getValue();}
                }
                for(Map.Entry<Integer,Integer>entry:arrayProducts.entrySet())
                {
                    int b=entry.getKey();
                    int c=entry.getValue();
                    if(c==a)
                    {sB.append("product id: "+b).append("\n");}
                }
            }
        }
        return sB.toString();
    }
    //(21) find a task by id with Exception handling
    public static String findTaskById(int idTask)throws ExceptionMessage
    {
        StringBuilder sB=new StringBuilder();
        //Exception handling
        if(idTask<=0)
        {throw new ExceptionMessage("ID must be positive.");}
        Task task=returnTaskById(idTask);
        if(task==null)
        {sB.append("this task is not found.").append("\n");}
        else
        {
            sB.append("task information: ").append("\n");
            sB.append(task.printInfo()).append("\n");
        }
        return sB.toString();
    }
    //(22)add a task to a product line with Exception handling
    public static void addTaskToProductLine(int idTask,int idProductLine)throws ExceptionMessage
    {
        //Exception handling
        if(idTask<=0)
        {throw new ExceptionMessage("ID must be positive.");}
        if(idProductLine<=0)
        {throw new ExceptionMessage("ID must be positive.");}
        ProductLine productLine=returnProductLineById(idProductLine);
        Task task=returnTaskById(idTask);
        if(task==null)
        {
            JOptionPane.showMessageDialog(null,"this task is not found.");
            return;
        }
        if(productLine==null)
        {
            JOptionPane.showMessageDialog(null,"this product line is not found.");
            return;
        }
        if(task.getProductLine()!=null)
        {
            JOptionPane.showMessageDialog(null,"this task is added to the product line: "+task.getProductLine().getId());
            return;
        }
        task.setProductLine(productLine);
        productLine.getTasks().add(task);
        JOptionPane.showMessageDialog(null,"done.");
    }
    //(23) show the reserved items
    public static String showReservedItems()
    {
        StringBuilder sB=new StringBuilder();
        if(reservedItems.isEmpty())
        {sB.append("there is no reserved items.").append("\n");}
        else
        {
            sB.append("reserved items: ").append("\n");
            for(Map.Entry<Item,Task>entry:reservedItems.entrySet())
            {
                sB.append("item id: ").append(entry.getKey().getId()).append("\n");
                sB.append("task id: ").append(entry.getValue().getId()).append("\n");
            }
        }
        return sB.toString();
    }
    //(24)show products in the factory
    public static String showAllProductsInFactory()
    {
        StringBuilder sB=new StringBuilder();
        if(products.isEmpty())
        {sB.append("there is no products.").append("\n");}
        else
        {
            sB.append("All products in the factory: ").append("\n");
            for(Product product:products)
            {sB.append(product.printInfo()).append("\n");}
        }
        return sB.toString();
    }
    //(25) add a product to the factory
    public static void addProductToFactory(Product product)
    {
        //no duplication
        int idProduct=product.getId();
        for(Product p:products)
        {
            if(p.getId()==idProduct)
            {
                JOptionPane.showMessageDialog(null,"this product is existed.");
                return;
            }
        }
        products.add(product);
        JOptionPane.showMessageDialog(null,"done.");
    }
    //(26) show all product lines
    public static String showAllProductLines()
    {
        StringBuilder sB=new StringBuilder();
        if(productLines.isEmpty())
        {sB.append("there is no productLines yet.").append("\n");}
        else
        {
            sB.append("product lines: ").append("\n");
            for(ProductLine pL:productLines)
            {sB.append(pL.printInfo()).append("\n");}
        }
        return sB.toString();
    }
    //(27) show finished products and their quantities
    public static String showFinishedProductsAndTheirQuantities()
    {
        StringBuilder sB=new StringBuilder();
        if(finishedProductsAndTheirQuantities.isEmpty())
        {sB.append("There is no finished products yet.").append("\n");}
        else
        {
            sB.append("finished products: ").append("\n");
            for(Map.Entry<Product,Integer>entry:finishedProductsAndTheirQuantities.entrySet())
                {
                    sB.append("product id: ").append(entry.getKey().getId()).append("\n");
                    sB.append("quantity: ").append(entry.getValue()).append("\n");
                }
        }
        return sB.toString();
    }
    //(28) show all tasks in factory
    public static String showAllTasks()
    {
        StringBuilder sB=new StringBuilder();
        if(tasks.isEmpty())
        {sB.append("there is no tasks yet.").append("\n");}
        else
        {
            sB.append("tasks: ").append("\n");
            for(Task t:tasks)
            {sB.append(t.printInfo()).append("\n");}
        }
        return sB.toString();
    }
    //(29) remove a product from the factory with Exception handling
    public static void removeProductFromFactory(int idProduct)throws ExceptionMessage
    {
        //Exception handling
        if(idProduct<=0)
        {throw new ExceptionMessage("product id must be positive");}
        Product product=returnProductById(idProduct);
        if(!products.contains(product))
        {JOptionPane.showMessageDialog(null,"this product is not found.");}
        else
        {
            products.remove(product);
            JOptionPane.showMessageDialog(null,"done.");
        }
    }
    //(30) playing a task with Exception handling
    public static void playingTask(int idTask)throws ExceptionMessage
    {
        //Exception handling
        if(idTask<=0)
        {throw new ExceptionMessage("ID must be positive.");}
        Task task=returnTaskById(idTask);
        if(task==null)
        {throw new ExceptionMessage("this task is not found in the factory.");}
        for(Map.Entry<Item,Integer>entry:task.getProduct().getItemsAndTheirRequiredQuantities().entrySet())
        {
            if(findReservedItem(entry.getKey())&&reservedItems.get(entry.getKey()).getId()!=task.getId())
            {
                JOptionPane.showMessageDialog(null,"you cann't run this task because there is some reserved items for another task.");
                return;
            }
        }
        for(Map.Entry<Item,Integer>entry:task.getProduct().getItemsAndTheirRequiredQuantities().entrySet())
        {
            if(!existedItems.contains(entry.getKey()))
            {
                JOptionPane.showMessageDialog(null,"you cann't run this task because this item "+entry.getKey()+" is not found.");
                return;
            }
        }
        if(task.getProductLine()==null)
        {
            JOptionPane.showMessageDialog(null,"you cann't run this task because it is not added to a product line.");
            return;
        }
        if(task.getProductLine().getStatus()==ProductLine.Status.stopped||task.getProductLine().getStatus()==ProductLine.Status.maintenance)
        {
            JOptionPane.showMessageDialog(null,"you cann't run this task because the product line is: "+task.getProductLine().getStatus());
            return;
        }
        boolean b=false;
        for(Map.Entry<Item,Integer>e:task.getProduct().getItemsAndTheirRequiredQuantities().entrySet())
        {
            if(!(e.getKey().getAvailableQuantity()>=e.getValue()+e.getKey().getMinAllowed()))
            {b=true;}
        }
        if(b==true)
        {
            JOptionPane.showMessageDialog(null,"this task started but it is waiting for supplying items. (a)");
            task.setStatus(Task.Status.waiting);
        }
        JOptionPane.showMessageDialog(null,"done.");
        Thread thread=new Thread(task);
        thread.start();
    }
    //(31)remove a task with Exception handling
    public static void removeTask(int idTask)throws ExceptionMessage
    {
        //Exception handling
        if(idTask<=0)
        {throw new ExceptionMessage("ID must be positive.");}
        Task task=returnTaskById(idTask);
        if(task==null)
        {JOptionPane.showMessageDialog(null,"this task is not found.");}
        else
        {
            tasks.remove(task);
            task.getProductLine().getTasks().remove(task);
            JOptionPane.showMessageDialog(null,"done.");
        }
    }
    //(32) reserve an item with Exception handling
    public static void reserveItem(int idItem,int idTask)throws ExceptionMessage
    {
        //Exception handling
        if(idItem<=0)
        {throw new ExceptionMessage("item id must be positive.");}
        if(idTask<=0)
        {throw new ExceptionMessage("task id must be positive.");}
        Item item=returnItemById(idItem);
        Task task=returnTaskById(idTask);
        if(item==null)
        {throw new ExceptionMessage("this item is not found.");}
        if(task==null)
        {throw new ExceptionMessage("this task is not found.");}
        if(reservedItems.containsKey(item))
        {
            JOptionPane.showMessageDialog(null,"you cannot reserve this item because it is reserved for another task.");
            return;
        }
        reservedItems.put(item,task);
        JOptionPane.showMessageDialog(null,"done.");
    }
    //(33) find an item by id with Exception handling
    public static String findItemById(int idItem)throws ExceptionMessage
    {
        StringBuilder sB=new StringBuilder();
        //Exception handling
        if(idItem<=0)
        {throw new ExceptionMessage("ID must be positive.");}
        Item item=returnItemById(idItem);
        if(item==null)
        {sB.append("not found.").append("\n");}
        else
        {
            sB.append("item information: ").append("\n");
            sB.append(item.printInfo()).append("\n");
        }
        return sB.toString();
    }
    //(34) find product by id with Exception handling
    public static String findProductById(int idProduct)throws ExceptionMessage
    {
        StringBuilder sB=new StringBuilder();
        //Exception handling
        if(idProduct<=0)
        {throw new ExceptionMessage("ID must be positive.");}
        Product product=returnProductById(idProduct);
        if(product==null)
        {sB.append("not found.").append("\n");}
        else
        {
            sB.append("product information: ").append("\n");
            sB.append(product.printInfo()).append("\n");
        }
        return sB.toString();
    }
    //(35) find product line by id with Exception handling
    public static String findProductlineById(int idProductLine)throws ExceptionMessage
    {
        StringBuilder sB=new StringBuilder();
        //Exception handling
        if(idProductLine<=0)
        {throw new ExceptionMessage("ID must be positive.");}
        ProductLine productLine=returnProductLineById(idProductLine);
        if(productLine==null)
        {sB.append("not found.").append("\n");}
        else
        {
            sB.append("product line information: ").append("\n");
            sB.append(productLine.printInfo()).append("\n");
        }
        return sB.toString();
    }
    // (36) save inventory state to text file with Exception handling
    public static void saveInventoryToFile(String fileName)throws ExceptionMessage
    {
        if (fileName==null||fileName.isBlank())
        {throw new ExceptionMessage("file name cannot be empty.");}
        try (PrintWriter writer=new PrintWriter(new FileWriter(fileName,true)))
        {
            writer.println("Inventory Snapshot Date: " + new java.util.Date());
            writer.println("ٌٌexisted Items: ");
            if(existedItems.isEmpty())
            {writer.println("No items in inventory.");}
            else
            {
                for(Item item:existedItems)
                {
                    writer.println("Item ID: "+item.getId());
                    writer.println("Name: "+item.getName());
                    writer.println("Category: "+item.getCategory());
                    writer.println("Price: "+item.getPrice());
                    writer.println("Available Quantity: "+item.getAvailableQuantity());
                    writer.println("Minimum Allowed: "+item.getMinAllowed());
                }
            }
            writer.println("finished products: ");
            if(finishedProductsAndTheirQuantities.isEmpty())
            {writer.println("No finished products.");}
            else
            {
                for(Map.Entry<Product,Integer>entry:finishedProductsAndTheirQuantities.entrySet())
                {
                    writer.println("Product ID: "+entry.getKey().getId());
                    writer.println("Product Name: "+entry.getKey().getName());
                    writer.println("Quantity: "+entry.getValue());
                }
            }
            writer.println("reserved items: ");
            if(reservedItems.isEmpty())
            writer.println("No reserved items.");
            else
            {
                for(Map.Entry<Item,Task>entry:reservedItems.entrySet())
                {
                    writer.println("Item ID: "+entry.getKey().getId());
                    writer.println("Reserved for Task ID: "+entry.getValue().getId());
                }
            }
            JOptionPane.showMessageDialog(null,"Inventory state saved successfully to "+fileName);
        }
        catch(java.io.IOException e)
        {throw new ExceptionMessage("Error while writing inventory file.");}
    }
    //(37) save the status of the stock every day
    public static void saveDaily() 
    {
        String fileName="inventory.txt";
        new Thread(()-> 
        {
            while(true) 
            {
                try 
                {saveInventoryToFile(fileName);}
                catch(ExceptionMessage e) 
                {ErrorLogger.log(e.getMessage());}
                try 
                {Thread.sleep(24*60*60*1000);} 
                catch (InterruptedException ex) 
                {}
            }
        }).start();
    }
    //38 read from csv
    public static void loadInventoryFromCSV(String fileName)throws ExceptionMessage
    {
        if(fileName==null||fileName.isBlank())throw new ExceptionMessage("File name cannot be empty.");
        try(BufferedReader reader=new BufferedReader(new FileReader(fileName)))
        {
            String line;
            while((line=reader.readLine())!=null)  
            {
                if(line.isBlank())continue;
                String[] parts=line.split(",");
                if(parts.length==6)
                {
                    int id=Integer.parseInt(parts[0].trim());
                    String name=parts[1].trim();
                    String category=parts[2].trim();
                    double price=Double.parseDouble(parts[3].trim());
                    int availableQty=Integer.parseInt(parts[4].trim());
                    int minAllowed=Integer.parseInt(parts[5].trim());
                    existedItems.add(new Item(id,name,category,price,availableQty,minAllowed));
                }
                else if(parts.length>=4&&(parts.length-2)%2==0)
                {
                    int id=Integer.parseInt(parts[0].trim());
                    String name=parts[1].trim();    
                    Map<Item,Integer>requiredItems=new HashMap<>();
                    for(int i=2;i<parts.length;i+=2)
                    {   
                        int itemId=Integer.parseInt(parts[i].trim());
                        int qtyNeeded=Integer.parseInt(parts[i+1].trim());
                        Item item=returnItemById(itemId);
                        if(item==null)throw new ExceptionMessage("Item ID "+itemId+" not found for product "+id);
                        requiredItems.put(item,qtyNeeded);
                    }
                    products.add(new Product(id,name,(HashMap<Item,Integer>)requiredItems));
                }
            }
        }
        catch(IOException|NumberFormatException e)
        {throw new ExceptionMessage("Error reading inventory CSV: "+e.getMessage());}
    }
    //(helper)
    public static void addFinishedProductToStock(Product finishedProduct,int quantity)
    {
        boolean b=false;
        for(Map.Entry<Product,Integer>entry:finishedProductsAndTheirQuantities.entrySet())
        {
            if(finishedProduct==entry.getKey())
            {
                int q=entry.getValue();
                entry.setValue(quantity+q);
                b=true;
                break;
            }
        }
        if(b==true)
        {}
        else
        {finishedProductsAndTheirQuantities.put(finishedProduct,quantity);}
    }
    //(helper)
    public static ProductLine returnProductLineById(int idProductLine)
    {
        ProductLine p=null;
        for(ProductLine pL:productLines)
        { 
            if(pL.getId()==idProductLine)
            {
                p=pL;
                break;
            }
        }
        return p;
    }
    //(helper)
    public static Item returnItemById(int id)
    {
        Item item=null;
        for(Item existedItem:existedItems)
        {
            if(existedItem.getId()==id)
            {
                item=existedItem;
                break;
            }
        }
        return item;
    }
    //(helper)
    public static Product returnProductById(int idProduct)
    {
      Product p=null;
        for(Product product:products)
        {
            if(product.getId()==idProduct)
            {
                p=product;
                break;
            }
        }
        return p;  
    }
    //(helper)
    public static Boolean findReservedItem(Item item)
    {
        Boolean b=false;
        if(reservedItems.containsKey(item))
        {b=true;}
        return b;
    }
    //(helper)
    public static Task returnTaskById(int idTask)
    {
        Task task=null;
        for(Task t:tasks)
        {
            if(t.getId()==idTask)
            {
                task=t;
                break;
            }
        }
        return task;
    }
    //helper(10)
    public static Boolean available(Item item)
    {
        Boolean b=true;
        if(findReservedItem(item))
        {b=false;}
        return b;
    }
    //helper(10)
    public static Boolean quantityIsOver(Item item)
    {
        Boolean b=false;
        if(item.getAvailableQuantity()==0)
        {b=true;}
        return b;
    }
    //helper(10)
    public static Boolean underMinAllowed(Item item)
    {
        Boolean b=false;
        if(item.getAvailableQuantity()<item.getMinAllowed())
        {b=true;}
        return b;
    }
}