package VECTORS;
import java.io.Serializable;
import java.util.RandomAccess;
import java.util.Vector;

public class vetor {
    public static void main(String[] args) {
        Vector<String> vec = new Vector<>();
        // Vector vec = new Vector<>();

        vec.add("10");
        vec.add("vetri");
        vec.add(null);
        vec.addElement("12345"); // Always Use This For Vector
        vec.add(3,"30");

        System.out.println(".........................................");

        System.out.println("Capacity : "+vec.capacity());
        System.out.println(vec);
        System.out.println(".........................................");
        System.out.println(vec instanceof RandomAccess);
        System.out.println(vec instanceof Serializable);
        System.out.println(vec instanceof Cloneable);

        System.out.println(".........................................");
        System.out.println(vec+"\n");
        System.out.println("Element at 1st index :"+vec.elementAt(1));
        System.out.println("First Ele :"+vec.firstElement());
        System.out.println("Last Ele :"+vec.lastElement());
        System.out.println(vec.get(0));

        System.out.println(".........................................");
        System.out.println(vec.remove(2));
        vec.removeElement(null);
        vec.removeElementAt(1);
        System.out.println(vec);

        System.out.println(".........................................");
        vec.removeAllElements();
        System.out.println("After Removing All Elements :"+vec);

        System.out.println("check");

    }
}
