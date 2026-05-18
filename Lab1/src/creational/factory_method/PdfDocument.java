package creational.factory_method;

public record PdfDocument(DocumentType documentType) implements Document {

    @Override
    public String toString() {
        return "a PDF document: " + documentType;
    }
    
}
