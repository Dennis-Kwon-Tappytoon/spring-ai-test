package me.kkywalk2.springaitest.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import me.kkywalk2.springaitest.dto.TranslationRequest;
import me.kkywalk2.springaitest.dto.TranslationResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class TranslationService {

    private static final Logger log = LoggerFactory.getLogger(TranslationService.class);

    private final ChatClient chatClient;
    private final ObjectMapper objectMapper;

    public TranslationService(ChatClient chatClient, ObjectMapper objectMapper) {
        this.chatClient = chatClient;
        this.objectMapper = objectMapper;
    }

    public TranslationResponse translate(TranslationRequest request) {
        String userMessage = buildUserMessage(request);

        log.debug("Sending translation request for text: {}", request.getText());

        // QuestionAnswerAdvisor가 자동으로 VectorStore에서 유사 문서를 검색하여 context로 주입
        String response = chatClient.prompt()
            .user(userMessage)
            .call()
            .content();

        log.debug("Received translation response: {}", response);

        return parseTranslationResponse(response, request.getText());
    }

    private String buildUserMessage(TranslationRequest request) {
        StringBuilder message = new StringBuilder();
        message.append("Translate the following text: ").append(request.getText());

        if (request.getContext() != null && !request.getContext().isBlank()) {
            message.append("\nScene context: ").append(request.getContext());
        }

        return message.toString();
    }

    private TranslationResponse parseTranslationResponse(String jsonResponse, String originalText) {
        try {
            String cleanedJson = extractJson(jsonResponse);
            JsonNode jsonNode = objectMapper.readTree(cleanedJson);

            return TranslationResponse.builder()
                .original(jsonNode.has("original") ? jsonNode.get("original").asText() : originalText)
                .french(jsonNode.get("french").asText())
                .german(jsonNode.get("german").asText())
                .notes(jsonNode.has("notes") ? jsonNode.get("notes").asText() : "")
                .build();
        } catch (Exception e) {
            log.error("Failed to parse translation response: {}", jsonResponse, e);
            return TranslationResponse.builder()
                .original(originalText)
                .french("Translation error")
                .german("Translation error")
                .notes("Failed to parse AI response: " + e.getMessage())
                .build();
        }
    }

    private String extractJson(String response) {
        int startIndex = response.indexOf("{");
        int endIndex = response.lastIndexOf("}");
        if (startIndex != -1 && endIndex != -1 && endIndex > startIndex) {
            return response.substring(startIndex, endIndex + 1);
        }
        return response;
    }
}
