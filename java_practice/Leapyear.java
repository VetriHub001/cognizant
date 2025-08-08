import java.util.*;
// import java.io.*;

public class Leapyear{
    public static void main(String a[]){

        Scanner sc = new Scanner(System.in);
        
        int year;
        while(true){
            System.err.println("Enter : ");
            year = sc.nextInt();
            check(year);
            if(year == 0){
                sc.close();
                System.exit(0);
            }
        }

    }

    public static void check(int n){
        if((n%400 == 0) || (n%4 == 0) && (n%100 != 0)){
            System.err.println("Leap Year");
        }else{
            System.err.println("Not Leap Year");
        }
    }
}