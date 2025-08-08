package MultiThreading;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Start of Main()...");
        BGMI bgmi = new BGMI();
        Thread t = new Thread(bgmi,"Thread-bgmi");
        System.out.println("Thread : "+t.getName()+" is NEW State...");
        t.start();
        System.out.println("Thread : "+t.getName()+" is Runnable State...");
        try{
            t.join();
            System.out.println("Thread : "+t.getName()+" is terminated...");
        }catch(InterruptedException e){
           e.printStackTrace();
        }
        System.out.println("End Of Main()...");
    }
}