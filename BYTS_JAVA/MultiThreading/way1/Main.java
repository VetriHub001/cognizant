package MultiThreading.way1;

public class Main {
    public static void main(String[] args) {
        System.out.println("In Main()....");
        YouTube youtube = new YouTube();

        //youtube.run();   Generel method call
        youtube.start();
        for(int i =0;i<10;i++){
            System.out.println("Main() :"+i);
        }         
        System.out.println("End Of Main()....");
    }
}
