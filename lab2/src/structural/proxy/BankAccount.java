package structural.proxy;

public class BankAccount implements Bank {

    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    @Override
    public void withdraw(String pin, double amount) {
        if (amount > balance) {
            System.out.println("Помилка: Недостатньо коштів на рахунку.");
        } else {
            balance -= amount;
            System.out.println("Успішно знято " + amount + " грн. Залишок: " + balance + " грн.");
        }
    }

    @Override
    public double getBalance(String pin) {
        return balance;
    }
    
}
