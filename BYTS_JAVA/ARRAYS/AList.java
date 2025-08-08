package ARRAYS;

import java.util.ArrayList;
import java.util.List;

import java.util.RandomAccess;
import java.lang.Cloneable;
import java.io.Serializable;

public class AList {  //Array List
    public static void main(String[] args) {

        // List lst1 = new ArrayList<>();
        // ArrayList lst2 = new ArrayList<>();

        List<Integer> lst1 = new ArrayList<>();            //Generic List  
        ArrayList<String> lst2 = new ArrayList<>();        

        lst1.add(10);
        lst1.add(10);
        lst1.add(null);

        lst2.add("bala");
        lst2.add("hello");

        lst2.add(1,"Samantha");
        lst2.add(3,"Tamanna");
        lst2.add(0,"test");
        lst2.add(2,"vetri");

        System.out.println(lst1);
        System.out.println(lst2);
        // lst2.stream().forEach(System.out::println);          // These are giving Warnings 

        System.out.println("..........................................");

        for(int i=0;i<lst2.size();i++){
            System.out.println(lst2.get(i));  // get by index
        }

        System.out.println("..........................................");
        for(Integer num : lst1){
            System.out.println(num);
        }

        System.out.println("..........................................");

        // Random Access
        System.out.println(lst2 instanceof RandomAccess);

        //Serializable
        System.out.println(lst2);
        System.out.println(lst2 instanceof Serializable);
        // SerializationExample serial = new SerializationExample();
        // serial.main(args);

        //Object cloning
        System.out.println(lst2 instanceof Cloneable);
        // lst2.stream().forEach(System.out::printf);

        // remove using index
        lst2.remove(1);
        lst2.remove(String.valueOf("test"));  // remove by value
        lst1.remove(Integer.valueOf(10));       // if multiple elements are there ,then it will remove first occurence.
        System.out.println(lst2);
        System.out.println(lst1);

    }
}

