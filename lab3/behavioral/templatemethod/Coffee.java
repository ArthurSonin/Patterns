package behavioral.templatemethod;

public class Coffee extends BeverageTemplate {
    @Override
    protected void brew() {
        System.out.println("Пропускання окропу через мелену каву...");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Додавання цукру та молока...");
    }
}