package creational.factory_method;

public record TxtDocument(DocumentType documentType) implements Document {

    @Override
    public String toString() {
        return "a TXT document: " + documentType;
    }

}
