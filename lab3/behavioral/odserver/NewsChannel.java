package behavioral.odserver;

public class NewsChannel implements Observer {
    final private String name;

    public NewsChannel(String name) {
        this.name = name;
    }

    @Override
    public void update(String news) {
        System.out.println(name + " отримав термінову новину: " + news);
    }
}