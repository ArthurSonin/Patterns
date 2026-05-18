package structural.bridge;

public class BluetoothConnection implements ConnectionType {
    
    @Override
    public void connect() {
        System.out.println("Встановлено Bluetooth-з'єднання..."); 
    }
   
    @Override
    public void transmitSignal() {
        System.out.println("Передача аудіопотоку через радіохвилі."); 
    }
}
