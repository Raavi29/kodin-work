class Race extends Thread 
{    
    static int count = 0;    
    private final int iterations;    
    private final boolean useSynchronization;    
    public Race(int iterations, boolean useSynchronization) 
    {        
        this.iterations = iterations;        
        this.useSynchronization = useSynchronization;    
    }    
    @Override    
    public void run() 
    {        
        if (iterations <= 0) 
        {            
            return;        
        }        
        for (int i = 0; i < iterations; i++) 
        {            
            if (useSynchronization) 
            {                
                synchronized (Race.class) 
                {                    
                    count++;                
                }            
            } 
            else 
            {                
                count++;            
            }        
        }    
    }
}
public class Main 
{    
    private static int runExperiment(int iterations, boolean useSynchronization) 
    {        
        Race.count = 0;        
        Race t1 = new Race(iterations, useSynchronization);        
        Race t2 = new Race(iterations, useSynchronization);        
        t1.start();        
        t2.start();        
        try 
        {            
            t1.join();            
            t2.join();        
        } catch (InterruptedException e) 
        {            
            Thread.currentThread().interrupt();            
            System.out.println("Thread execution interrupted.");        
        }        
        return Race.count;    
    }    
    public static void main(String[] args) 
    {        
        final int incrementsPerThread = 100000;        
        final int expectedCount = incrementsPerThread * 2;        
        final int runs = 5;        
        if (incrementsPerThread <= 0 || runs <= 0) 
        {            
            System.out.println("Invalid configuration parameters.");            
            return;        
        }        
        System.out.println("=== Part A: Without Synchronization ===");        
        for (int run = 1; run <= runs; run++) 
        {            
            int actual = runExperiment(incrementsPerThread, false);            
            System.out.println("Run " + run + " -> Expected: " + expectedCount + ", Actual: " + actual);        
        }        
        System.out.println("\n=== Part B: With Synchronization ===");        
        for (int run = 1; run <= runs; run++) 
        {            
            int actual = runExperiment(incrementsPerThread, true);            
            System.out.println("Run " + run + " -> Expected: " + expectedCount + ", Actual: " + actual);        
        }    
    }
}