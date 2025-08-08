package Queue;

import java.util.Queue;
import java.util.PriorityQueue;

// methods
// 1.offer(Element e);
// 2.poll();
// 3.peek();
// 4.element(); 

public class Pqueue {
    public static void main(String[] args) {
        Queue<String> process = new PriorityQueue<String>();
        process.offer("Ms.Dhoni");
        process.offer("Virat");
        process.offer("Sachine");
        process.offer("Sewake");

        System.out.println(process);

        System.out.println(process.peek());
        System.out.println(process.element());

        System.out.println(process);

        System.out.println(process.poll());
        System.out.println(process);
    }
}
