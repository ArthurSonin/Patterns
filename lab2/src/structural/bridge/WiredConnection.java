package structural.bridge;

public class WiredConnection implements ConnectionType {
    
    @Override
    public void connect() {
        System.out.println("Кабель підключено до роз'єму."); 
    }
    
    @Override
    public void transmitSignal() {
        System.out.println("Передача аналогового сигналу через мідний дріт."); 
    }
}
