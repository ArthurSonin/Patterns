package structural.facade;

public class AirConditioner {

    public void setTemperature(int temp) { System.out.println("Кондиціонер: встановлено " + temp + "°C"); }
    
    public void stop() { System.out.println("Кондиціонер вимкнено"); }
    
}
