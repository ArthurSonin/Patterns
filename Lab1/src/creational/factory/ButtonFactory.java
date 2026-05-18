package creational.factory;

public class ButtonFactory {

    public static Button createButton(ButtonType buttonType) {
        switch (buttonType) {
            case ICON -> { return new IconButton(); }
            case RADIO -> { return new RadioButton(); }
            case TEXT -> { return new TextButton(); }
            default -> throw new IllegalArgumentException("Unknown ButtonType");
        }
    }

}
