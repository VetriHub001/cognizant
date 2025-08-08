package MultiThreading;

public class BGMI implements Runnable {
    @Override
    public void run(){
        System.out.println("Thread : "+Thread.currentThread().getName()+" is in running State... ");
        try{
            Thread.sleep(1000); // 1 Second
            System.out.println("Thread : "+Thread.currentThread().getName()+" is in Timed_Waiting State... ");
        }catch(InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("Thread : "+Thread.currentThread().getName()+" is in about to terminate... ");
    }
    public void process(Thread t){
        System.out.println("Thread : "+t.getName()+" is in Waiting State... ");
    }
}
