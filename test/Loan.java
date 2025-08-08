class Loan {
    private static int idCounter = 1000;
    private final int loanId;
    private final String borrowerName;
    private final double principal;
    private final double annualInterestRate;
    private final int termInYears;
    private double balance;

    public Loan(String borrowerName, double principal, double annualInterestRate, int termInYears) {
        this.loanId = idCounter++;
        this.borrowerName = borrowerName;
        this.principal = principal;
        this.annualInterestRate = annualInterestRate;
        this.termInYears = termInYears;
        this.balance = principal;
    }

    public int getLoanId() {
        return loanId;
    }

    public double calculateMonthlyPayment() {
        double monthlyRate = (annualInterestRate / 100) / 12;
        int totalMonths = termInYears * 12;
        return (principal * monthlyRate) / (1 - Math.pow(1 + monthlyRate, -totalMonths));
    }

    public void makePayment(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Payment successful! New balance: " + balance);
        } else {
            System.out.println("Invalid payment amount.");
        }
    }

    public void displayLoanDetails() {
        System.out.println("Loan ID: " + loanId);
        System.out.println("Borrower: " + borrowerName);
        System.out.println("Principal: " + principal);
        System.out.println("Annual Interest Rate: " + annualInterestRate + "%");
        System.out.println("Term (Years): " + termInYears);
        System.out.println("Monthly Payment: " + calculateMonthlyPayment());
        System.out.println("Remaining Balance: " + balance);
    }
}
