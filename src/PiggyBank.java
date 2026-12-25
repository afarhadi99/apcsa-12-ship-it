// Provided. Notice: there is no Swing in this file.
public class PiggyBank {
    private int balance;

    public PiggyBank() {
        balance = 0;
    }

    public void deposit(int amount) {
        balance += amount;
    }

    public boolean withdraw(int amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public void reset() {
        balance = 0;
    }

    public int getBalance() {
        return balance;
    }
}
