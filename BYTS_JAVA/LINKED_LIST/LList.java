package LINKED_LIST;

import java.util.LinkedList;
import java.util.List;
import java.util.RandomAccess;
import java.lang.Cloneable;
import java.io.Serializable;

public class LList {
    public static void main(String[] args) {
        List<String> fruits = new LinkedList<String>();
        fruits.add(null);
        fruits.addLast("Orange");
        fruits.add("Jerry");
        fruits.add("Apple");
        fruits.addFirst("Banana");
        System.out.println(fruits);
        
        System.out.println("..................................");

        System.out.println(fruits.removeFirst());
        System.out.println(fruits);
        System.out.println(fruits.removeLast());
        System.out.println(fruits);

        System.out.println(fruits instanceof Serializable);  // True
        System.out.println(fruits instanceof Cloneable);     // True
        System.out.println(fruits instanceof RandomAccess);  // False
        
    }
}
