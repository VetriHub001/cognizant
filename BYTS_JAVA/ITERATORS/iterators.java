package ITERATORS;
import java.util.*;

public class iterators {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<Integer>();

        numbers.add(143);
        numbers.add(1,123);

        Iterator<Integer> it = numbers.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}
