package structural.proxy;

public class ATMProxy implements Bank {

    private final BankAccount Account;
    private final String correctPin = "1234";

    public ATMProxy(BankAccount account) {
        this.Account = account;
    }

    private boolean isPinValid(String pin) {
        if (pin.equals(correctPin)) {
            System.out.println("ПІН-код вірний. Доступ дозволено.");
            return true;   
        } else {
            System.out.println("Помилка: Невірний ПІН-кod.");
            return false;

        }
    }

    @Override
    public void withdraw(String pin, double amount) {
        if (isPinValid(pin)) {
            Account.withdraw(pin, amount);
        }
    }
    
    @Override
    public double getBalance(String pin) {
        if (isPinValid(pin)) {
            return Account.getBalance(pin);
        }
        return -1;
    }
}
