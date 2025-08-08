package SET;

import java.util.Set;
import java.util.HashSet;
// import java.util.Iterator;

public class HSet {
    public static void main(String[] args) {
        // System.out.println("SET.........");
        // Set set = new HashSet<>();   //Initial Capacity 16
        Set<String> set = new HashSet<String>();
        Set<Integer> capacityset1 = new HashSet<>(20);
        Set<Integer> capacityset2 = new HashSet<>(20,0.5f);

        set.add("Samantha");
        capacityset1.add(111);
        set.add("vetri");
        capacityset2.add(123);

        System.out.println(set);
        set.stream().forEach(System.out::println);

        // Iterator iterator = set.iterator();
        // while (iterator.hasNext()) {
        //     System.out.println(iterator.next());
        // }

    }
}
