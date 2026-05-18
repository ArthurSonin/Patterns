package creational.singleton;

public class Hospital {

    private volatile static Hospital hospital = null;

    private Hospital() {}

    public static Hospital getInstance() {
        if (hospital == null) {
            synchronized (Hospital.class) {
                if (hospital == null) {
                    hospital = new Hospital();
                }
            }
        }
        return hospital;
    }

    public String doctor() {
        return "Albert";
    }
    
}
