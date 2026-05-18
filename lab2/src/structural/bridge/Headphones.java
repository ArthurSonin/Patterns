package structural.bridge;

public class Headphones implements AudioDevice {
    
    private final ConnectionType connection;

    public Headphones(ConnectionType connection) {
        this.connection = connection;
    }

    @Override
    public void powerOn() { 
        System.out.print("Навушники: "); 
        connection.connect(); 
    }

    @Override
    public void playMusic() { 
        System.out.print("Грає музика у вухах: "); 
        connection.transmitSignal(); 
    }
}