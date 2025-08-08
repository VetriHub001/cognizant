package MultiThreading.way1;

public class YouTube extends Thread{
    public void run(){
        System.out.println("In run()...");
        for(int i=0;i<10;i++){
            System.out.println("run() :"+i);
        }
    }
    
    
}
