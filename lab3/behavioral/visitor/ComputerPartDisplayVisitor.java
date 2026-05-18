package behavioral.visitor;

public class ComputerPartDisplayVisitor implements ComputerPartVisitor {
    @Override
    public void visit(Keyboard keyboard) {
        System.out.println("Відвідувач: Перевіряю клавіатуру. Клавіші працюють.");
    }

    @Override
    public void visit(Monitor monitor) {
        System.out.println("Відвідувач: Перевіряю монітор. Пікселі в нормі.");
    }
}
