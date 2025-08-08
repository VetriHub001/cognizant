import java.util.*;

public class LoanManagementSystem {
    private static final List<Loan> loans = new ArrayList<>();
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\nLoan Management System");
            System.out.println("1. Create Loan");
            System.out.println("2. Make Payment");
            System.out.println("3. View Loan Details");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Borrower Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Principal Amount: ");
                    double principal = scanner.nextDouble();
                    System.out.print("Enter Annual Interest Rate (%): ");
                    double rate = scanner.nextDouble();
                    System.out.print("Enter Loan Term (Years): ");
                    int term = scanner.nextInt();
                    Loan newLoan = new Loan(name, principal, rate, term);
                    loans.add(newLoan);
                    System.out.println("Loan Created Successfully! Loan ID: " + newLoan.getLoanId());
                    break;
                case 2:
                    System.out.print("Enter Loan ID: ");
                    int loanId = scanner.nextInt();
                    System.out.print("Enter Payment Amount: ");
                    double payment = scanner.nextDouble();
                    for (Loan loan : loans) {
                        if (loan.getLoanId() == loanId) {
                            loan.makePayment(payment);
                            break;
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter Loan ID: ");
                    int viewId = scanner.nextInt();
                    for (Loan loan : loans) {
                        if (loan.getLoanId() == viewId) {
                            loan.displayLoanDetails();
                            break;
                        }
                    }
                    break;
                case 4:
                    System.out.println("Exiting system.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
