class CounterTask implements Runnable 
{    
    private final int maxCount;    
    public CounterTask(int maxCount) 
    {        
        this.maxCount = maxCount;    
    }    
    @Override    
    public void run() 
    {        
        if (maxCount <= 0) 
        {            
            System.out.println(Thread.currentThread().getName() + ": Nothing to count.");            
            return;        
        }        
        for (int i = 1; i <= maxCount; i++) 
        {            
            System.out.println(Thread.currentThread().getName() + " -> Count: " + i);            
            try 
            {                
                Thread.sleep(1000);            
            } 
            catch (InterruptedException e) 
            {                
                Thread.currentThread().interrupt();                
                System.out.println(Thread.currentThread().getName() + " was interrupted.");                
                return;            
            }        
        }    
    }
}
public class main 
{    
    public static void main(String[] args) 
    {        
        int limit = 10;        
        long startTime = System.currentTimeMillis();        
        Thread t1 = new Thread(new CounterTask(limit), "Thread-1");        
        Thread t2 = new Thread(new CounterTask(limit), "Thread-2");        
        t1.start();        
        t2.start();        
        try 
        {            
            t1.join();            
            t2.join();        
        } 
        catch (InterruptedException e) 
        {            
            Thread.currentThread().interrupt();            
            System.out.println("Main thread interrupted while waiting.");        
        }        
        long endTime = System.currentTimeMillis();        
        double elapsedSeconds = (endTime - startTime) / 1000.0;        
        System.out.println("\nBoth threads finished execution.");        
        System.out.printf("Total Execution Time: %.2f seconds%n", elapsedSeconds);        
        System.out.println("Analysis: Because both threads sleep concurrently (~1s per count across 10 counts), "                + "total runtime is ~10s instead of ~20s sequential execution (plus minor thread scheduling overhead).");    
    }
}