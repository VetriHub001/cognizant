package MultiThreading.sales;

import java.util.Arrays;

public class kfc {
    public static void main(String[] args) {
        SalesOperation sales = new SalesOperation(Arrays.asList(230,456,765,234));
        InvesmentOperation invesments = new InvesmentOperation(Arrays.asList(1230,2344,5678,234,45,667,34,88));

        sales.start();
        invesments.start();
        
        try{
            sales.join();
            invesments.join();
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }
        
        Integer profit = sales.getSum()- invesments.getSum();
        
        if(profit>0){
            System.err.println("Profit of : "+profit);
        }else{
            System.out.println("Loss of : "+profit);
        }
        

        // Daemon Thread
        // Thread.currentThread().setDaemon(true);
        // boolean  temp = Thread.currentThread().isDaemon();
        // System.out.println(temp);
        
    }
}
