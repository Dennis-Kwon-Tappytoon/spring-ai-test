package me.kkywalk2.springaitest.service;

import me.kkywalk2.springaitest.dto.TranslationExampleRequest;
import me.kkywalk2.springaitest.dto.TranslationExampleResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class TranslationExampleService {

    private static final Logger log = LoggerFactory.getLogger(TranslationExampleService.class);

    private final VectorStore vectorStore;

    public TranslationExampleService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public TranslationExampleResponse addExample(TranslationExampleRequest request) {
        String documentId = UUID.randomUUID().toString();

        String content = String.format(
            "English: '%s' | French: '%s' | German: '%s'",
            request.getEnglish(),
            request.getFrench(),
            request.getGerman()
        );

        Map<String, Object> metadata = Map.of(
            "tone", request.getTone() != null ? request.getTone() : "neutral",
            "context", request.getContext() != null ? request.getContext() : "general",
            "type", "translation_example"
        );

        Document document = new Document(documentId, content, metadata);

        vectorStore.add(List.of(document));

        log.info("Added translation example with ID: {}", documentId);

        return new TranslationExampleResponse(documentId, "Translation example added successfully");
    }
}
