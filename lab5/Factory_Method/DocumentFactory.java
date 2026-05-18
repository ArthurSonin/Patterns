package Factory_Method;

import java.util.Map;
import java.util.function.Function;

public class DocumentFactory {

    // Функціональна мапа: ключ — тип, значення — функція для створення об'єкта
    private static final Map<DocumentType, Function<DocumentType, Document>> REGISTRY = Map.of(
        DocumentType.PDF, PdfDocument::new,
        DocumentType.TXT, TxtDocument::new
    );

    public static Document createDocument(DocumentType type) {
        return REGISTRY.getOrDefault(type, t -> {
            throw new IllegalArgumentException("Тип не підтримується: " + t);
        }).apply(type);
    }
}