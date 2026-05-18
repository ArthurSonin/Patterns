package creational.factory_method;

public enum DocumentType {

    PDF("PDF Document"),
    TXT("TXT Document");

    private final String title;

    DocumentType(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return title;
    }
}
