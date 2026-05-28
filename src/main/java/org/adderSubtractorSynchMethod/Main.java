package org.adderSubtractorSynchMethod;

import java.util.concurrent.ExecutionException;

public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException 
    {
        {
             Count count = new Count();
             Adder adder = new Adder(count);
             Subtractor subtractor = new Subtractor(count);

             Thread t1 = new Thread(adder);
             Thread t2 = new Thread(subtractor);
               
             t1.start();
             t2.start();
              
             t1.join();
             t2.join();
             System.out.println(count.getValue());
        }
    }
}
