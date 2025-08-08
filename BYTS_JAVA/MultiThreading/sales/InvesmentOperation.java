package MultiThreading.sales;

import java.util.List;

public class InvesmentOperation extends Thread {
    private List<Integer> invesments;
    private Integer sum=0;

    public InvesmentOperation(List<Integer> invesments){
        this.invesments = invesments;
    }//Constructor

    public void run(){
        System.out.println("Calculating sum of invesments...");
        for(Integer inves : invesments){
            this.sum += inves;
        }
        System.out.println("Operation Completed...");
    }

    public Integer getSum(){
        return this.sum;
    }

}
