public class Transaction {
    private static Integer balance = 10000;
    private final Integer pin = 2345; 

    public boolean checkPin(Integer enteredPin) {
        return pin.equals(enteredPin);
    }

    public Boolean deposit(Integer amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }

    public Boolean withdraw(Integer amount) {
        if (amount > 0 && getBalance() >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public Integer getBalance() {
        return balance;
    }
}