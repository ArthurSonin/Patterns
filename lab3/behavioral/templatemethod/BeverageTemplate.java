package behavioral.templatemethod;

public abstract class BeverageTemplate {

    // Це і є Шаблонний метод
    public final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        addCondiments();
    }

    // Спільні кроки для всіх (реалізовані тут)
    private void boilWater() {
        System.out.println("Кип'ятіння води...");
    }

    private void pourInCup() {
        System.out.println("Наливання у чашку...");
    }

    // Кроки, які будуть відрізнятися (реалізують підкласи)
    protected abstract void brew();
    protected abstract void addCondiments();
}