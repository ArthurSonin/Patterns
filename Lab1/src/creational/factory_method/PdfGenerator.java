package creational.factory_method;

import java.util.EnumMap;
import java.util.Map;

public class PdfGenerator implements DocumentGenerator {

    private static final Map<DocumentType, PdfDocument> PDF_DOCUMENTS;

    static {
        PDF_DOCUMENTS = new EnumMap<>(DocumentType.class);
        for (DocumentType type : DocumentType.values()) {
            PDF_DOCUMENTS.put(type, new PdfDocument(type));
        }
    }

    @Override
    public Document createdocument(DocumentType documentType) {
        return PDF_DOCUMENTS.get(documentType);
    }

    @Override
    public String toString() {
        return "PDF Generator";
    }
    
}
