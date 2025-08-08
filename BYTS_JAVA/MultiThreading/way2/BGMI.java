package MultiThreading.way2;

public class BGMI implements Runnable {
    @Override
    public void run(){
        System.out.println("In BGMI and Game about Start...");
        for(int i=0;i<10;i++){
            System.out.println("Game() : "+i);
        }
        System.out.println("Game Closed...");
    }
}
