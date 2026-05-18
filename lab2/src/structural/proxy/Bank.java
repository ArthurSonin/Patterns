package structural.proxy;

public interface Bank {
    void withdraw(String pin, double amount);
    double getBalance(String pin);
    
}
