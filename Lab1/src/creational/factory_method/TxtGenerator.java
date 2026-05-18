package creational.factory_method;

import java.util.EnumMap;
import java.util.Map;

public class TxtGenerator implements DocumentGenerator {

    private static final Map<DocumentType, TxtDocument> TXT_DOCUMENTS;

    static {
        TXT_DOCUMENTS = new EnumMap<>(DocumentType.class);
        for (DocumentType type : DocumentType.values()) {
            TXT_DOCUMENTS.put(type, new TxtDocument(type));
        }
    }

    @Override
    public Document createdocument(DocumentType documentType) {
        return TXT_DOCUMENTS.get(documentType);
    }

    @Override
    public String toString() {
        return "TXT Generator";
    }

}
