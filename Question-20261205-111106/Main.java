import java.io.*;
import java.nio.file.*;
class StudentRecord implements Serializable 
{    
    private static final long serialVersionUID = 1L;    
    private final int id;    
    private final String name;    
    private final transient String sessionSecret;    
    public StudentRecord(int id, String name, String sessionSecret) 
    {        
        this.id = id;        
        this.name = name;        
        this.sessionSecret = sessionSecret;    
    }    
    @Override    
    public String toString() 
    {        
        return "StudentRecord{id=" + id + ", name='" + name + "', sessionSecret='" + sessionSecret + "'}";    
    }
}
public class Main 
{    
    private static final String FILE_PATH = "student.ser";    
    public static void main(String[] args) 
    {        
        StudentRecord original = new StudentRecord(101, "Aarav", "TEMP-TOKEN-99");        
        if (FILE_PATH == null || FILE_PATH.isBlank()) 
        {            
            System.out.println("Invalid file path.");            
            return;        
        }        
        try (FileOutputStream fos = new FileOutputStream(FILE_PATH);             
            ObjectOutputStream oos = new ObjectOutputStream(fos)) 
        {            
            oos.writeObject(original);            
            System.out.println("Serialized object: " + original);        
        } catch (IOException e) 
        {            
            System.out.println("Serialization error: " + e.getMessage());            
            return;        
        }        
        Path path = Path.of(FILE_PATH);        
        try 
        {            
            if (!Files.exists(path) || Files.size(path) == 0) 
            {                
                System.out.println("Serialized file is missing or empty; skipping deserialization.");                
                return;            
            }        
        } catch (IOException e) 
        {            
            System.out.println("File check error: " + e.getMessage());            
            return;        
        }        
        try (FileInputStream fis = new FileInputStream(FILE_PATH);             
            ObjectInputStream ois = new ObjectInputStream(fis)) 
        {            
            StudentRecord deserialized = (StudentRecord) ois.readObject();            
            System.out.println("Deserialized object: " + deserialized);        
        } catch (IOException | ClassNotFoundException e) 
        {            
            System.out.println("Deserialization error: " + e.getMessage());        
        }    
    }
}