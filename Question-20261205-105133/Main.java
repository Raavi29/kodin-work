class TransactionCounter 
{    
    int count = 0;    
    public void increment() 
    {        
        count++;    
    }
}
public class Main 
{    
    public static void main(String[] args) 
    {        
        final int incrementsPerThread = 10000;        
        final int numThreads = 2;        
        if (incrementsPerThread <= 0) 
        {            
            System.out.println("Increment count must be greater than 0.");            
            return;        
        }        
        TransactionCounter counter = new TransactionCounter();        
        Runnable task = () -> {            
            for (int i = 0; i < incrementsPerThread; i++) 
            {                
                counter.increment();            
            }        
        };        
        Thread thread1 = new Thread(task, "Thread1");        
        Thread thread2 = new Thread(task, "Thread2");        
        thread1.start();        
        thread2.start();        
        try 
        {            
            thread1.join();            
            thread2.join();        
        } catch (InterruptedException e) 
        {            
            Thread.currentThread().interrupt();            
            System.out.println("Thread execution interrupted.");            
            return;        
        }        
        int expectedCount = numThreads * incrementsPerThread;        
        System.out.println("Expected Count: " + expectedCount);        
        System.out.println("Actual Final Count: " + counter.count);    
    }
}