package SET.TreeSet;

import java.util.TreeSet;
// import java.util.Collection;
// import java.util.Comparator;
import java.util.SortedSet;
// import java.util.Set;

// DSA Implements - Red Black Tree 

public class TSet {
    public static void main(String[] args) {
        // Set<Integer> productIDList = new TreeSet<Integer>();
        SortedSet<Integer> productIDList = new TreeSet<Integer>();

        // productIDList.add(null); // null value not allowed in Red Black Tree
        productIDList.add(102);
        productIDList.add(103);   // Automatically Sorted by Acending order
        productIDList.add(101);
        productIDList.add(103);   
        
        System.out.println(productIDList);

        System.out.println(productIDList.tailSet(102));
        System.out.println(productIDList.headSet(103));


    }
}
