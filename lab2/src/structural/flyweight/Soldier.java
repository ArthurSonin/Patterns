package structural.flyweight;

public class Soldier implements Unitt {
    private final String type;
    private final int armor;
    private final String texture; 

    public Soldier(String type, int armor, String texture) {
        this.type = type;
        this.armor = armor;
        this.texture = texture;
    }

    @Override
    public void render(int x, int y) {
        System.out.println("Відображення " + type + 
                         " [Броня: " + armor + 
                         ", Текстура: " + texture + "] в точці (" + x + "," + y + ")");
        System.identityHashCode(this);
    }  
}
