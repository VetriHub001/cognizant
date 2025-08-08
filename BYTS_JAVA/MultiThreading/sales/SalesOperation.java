package MultiThreading.sales;

import java.util.List;

public class SalesOperation extends Thread {
    private List<Integer> sales;
    private Integer sum = 0;

    public SalesOperation(List<Integer> sales){
        this.sales = sales;
    }//Constructor

    public void run(){
        System.out.println("Calculation sum of sales...");
        for(Integer sale : sales){
            this.sum = sale;
        }
        System.out.println("Operation Completed...");
    }
    public Integer getSum(){
        return this.sum;
    }
}
