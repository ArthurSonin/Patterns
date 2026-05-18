package structural.bridge;

public class Speaker implements AudioDevice {
    private final ConnectionType connection;

    public Speaker(ConnectionType connection) {
        this.connection = connection;
    }

    @Override
    public void powerOn() { 
        System.out.print("Колонка: "); 
        connection.connect(); 
    }
    @Override
    public void playMusic() { 
        System.out.print("Гучний звук на всю кімнату: "); 
        connection.transmitSignal(); 
    }
}
