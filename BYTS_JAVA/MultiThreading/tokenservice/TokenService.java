package MultiThreading.tokenservice;

public class TokenService implements Runnable {
    private Integer token  = 1;
    private String counterName;

    private static final Object lock = new Object();

    public TokenService(String counterName){
        this.counterName = counterName;
    }

    @Override
    public synchronized void run(){
        while(true){
            synchronized (lock){
                if(token >= 5){
                    break;
                }
                System.out.println("Counter : "+this.counterName + "Token Number: "+this.token);
                token++;
                // try{
                //     Thread.sleep(500);
                // }
                // catch(InterruptedException e){
                //     e.printStackTrace();
                // }
            }
        }
    }
    
}
