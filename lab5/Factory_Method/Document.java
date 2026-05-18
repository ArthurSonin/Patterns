package Factory_Method;

public interface Document {
    DocumentType documentType();
}

record PdfDocument(DocumentType documentType) implements Document {
    @Override
    public String toString() {
        return "Це PDF документ типу: " + documentType;
    }
}

record TxtDocument(DocumentType documentType) implements Document {
    @Override
    public String toString() {
        return "Це TXT документ типу: " + documentType;
    }
}