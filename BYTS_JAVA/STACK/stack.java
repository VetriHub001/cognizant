package STACK;
import java.util.Stack;

public class stack {
    public static void main(String[] args) {
        Stack<String> history = new Stack<>();
        history.push(null);
        history.push("vetri");
        history.push("123");
        history.push("cat");

        System.out.println(history.pop());
        System.out.println(history.isEmpty());
        
        System.out.println(history.peek());
        System.out.println(history);

    }
}
