
import java.io.*;
public class ErrorLogger 
{
    private static final String fileName="error.txt";
    public static void log(String message) 
    {
        PrintWriter writer=null;
        try 
        {
            writer=new PrintWriter(new FileWriter(fileName,true));
            writer.println(message);
        }
        catch(IOException e)
        {System.err.println("Failed to write error message: "+e.getMessage());} 
        finally 
        {
            if(writer!=null) 
            {writer.close();}
        }
    }
}