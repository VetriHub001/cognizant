package FileOperation.langPackage.equals;

public class Main {
    public static void main(String[] args) {
        Actress actress1 = new Actress("Samanta",21,30);
        Actress actress2 = new Actress("Samanta",21,30);

        System.out.println(actress1.equals(actress2));
        
    }
}
