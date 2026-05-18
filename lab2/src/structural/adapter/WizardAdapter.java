package structural.adapter;

public class WizardAdapter implements Movable {
    private final Wizard wizard;

    public WizardAdapter(Wizard wizard) {
        this.wizard = wizard;
    }

    @Override
    public void move() {
        wizard.teleport();
    }
}
