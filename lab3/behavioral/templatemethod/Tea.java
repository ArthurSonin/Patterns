package behavioral.templatemethod;

public class Tea extends BeverageTemplate {
    @Override
    protected void brew() {
        System.out.println("Заварювання чаю у пакеті...");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Додавання лимону...");
    }
}