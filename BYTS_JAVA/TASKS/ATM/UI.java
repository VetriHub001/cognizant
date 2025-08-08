import java.util.Scanner;
public class UI {
    Scanner sc = new Scanner(System.in);
    Transaction tr = new Transaction(); 

    public boolean verifyPin() {
        final int MAX_ATTEMPTS = 3;
        int attempts = 0;
        while (attempts < MAX_ATTEMPTS) {
            System.out.print("Enter your 4-digit PIN: ");
            Integer enteredPin = sc.nextInt();
            if (tr.checkPin(enteredPin)) {
                System.out.println("PIN verified successfully!");
                return true;
            } else {
                System.out.println("Incorrect PIN. Try again.");
                attempts++;
            }
        }
        return false;
    }

    public void showMenu() {
        System.out.println("\n1. Deposit \n2. Withdraw \n3. Balance \n4. Exit");
    }

    public Integer getChoice() {
        System.out.print("Enter Your Choice: ");
        return sc.nextInt();
    }

    public void transaction(Integer choice) {
        Integer amount;
        switch (choice) {
            case 1:
                amount = getAmount();
                if (tr.deposit(amount)) {
                    System.out.println("Amount Deposited...");
                } else {
                    System.out.println("Deposit Failed");
                }
                break;
            case 2:
                amount = getAmount();
                if (tr.withdraw(amount)) {
                    System.out.println("Amount Withdrawn");
                } else {
                    System.out.println("Withdrawal Failed");
                }
                break;
            case 3:
                System.out.println("Balance Is: " + tr.getBalance());
                break;
            case 4:
                sc.close();
                System.exit(0);
            default:
                System.out.println("Invalid Choice...\nPlease try again..");
                break;
        }
    }

    public Integer getAmount() {
        System.out.print("Enter Amount: ");
        return sc.nextInt();
    }
}