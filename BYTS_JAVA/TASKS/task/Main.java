import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String number;
        System.out.print("Enter the number: ");
        number = sc.nextLine();

        checks ch = new checks();
        doubles d = new doubles();

        if (number.length() >= 13 && number.length() <= 16) {
            if (ch.check(number)) {
                d.twice(number);
            } else {
                System.out.print("It is not a valid card number.");
                System.exit(0);
            }
        } else {
            System.out.print("It is an invalid card number.");
            System.exit(0);
        }
        sc.close();
    }
}

class checks {
    public boolean check(String number) {
        if (number.charAt(0) == '4' || number.charAt(0) == '5' || number.charAt(0) == '6') {
            return true;
        } else if (number.startsWith("37")) {
            return true;
        } else {
            return false;
        }
    }
}

class doubles {
    void twice(String number) {
        int sum1 = 0;
        int sum2 = 0;
        int result;

        for (int i = number.length() - 2; i >= 0; i -= 2) {
            int n = Character.getNumericValue(number.charAt(i)) * 2;
            if (n >= 10) {
                n = n % 10 + n / 10; 
            }
            sum1 += n;
        }

        for (int i = number.length() - 1; i >= 0; i -= 2) {
            int n = Character.getNumericValue(number.charAt(i));
            sum2 += n;
        }

        result = sum1 + sum2;
        if (result % 10 == 0) {
            System.out.print("Yes, it is a valid card number.");
        } else {
            System.out.print("No, it is not a valid card number.");
        }
        System.exit(0);
    }
}
