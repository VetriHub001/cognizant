package MultiThreading.way2;

public class BMain {
    // main() is a Thread
    public static void main(String[] args) {
        System.out.println("In Main()...");
        BGMI bgmi = new BGMI();
        Thread t = new Thread(bgmi);
        t.start();
        for(int i=0;i<10;i++){
            System.out.println("In main():"+i);
        }
        System.out.println("End Of Main()...");
    }
}
