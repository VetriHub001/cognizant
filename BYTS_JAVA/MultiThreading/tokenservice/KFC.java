package MultiThreading.tokenservice;

public class KFC {
    public static void main(String[] args) {
        Thread counterA = new Thread(new TokenService("CounterA"));
        Thread counterB = new Thread(new TokenService("CounterB"));
        Thread counterC = new Thread(new TokenService("CounterC"));
    
        counterA.start();
        counterB.start();
        counterC.start();
    }

}
