package me.kkywalk2.springaitest.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    private static final String TRANSLATION_SYSTEM_PROMPT = """
        You are a professional webtoon translator specializing in maintaining
        the unique tone and style of webtoon dialogue.

        IMPORTANT GUIDELINES:
        1. Maintain the casual, expressive tone typical of webtoon dialogue
        2. Preserve any onomatopoeia or sound effects with appropriate localizations
        3. Keep character personality consistent with the provided examples
        4. Use informal language where appropriate for younger characters
        5. Preserve any humor or cultural references, adapting them when necessary

        Provide translations ONLY in the following JSON format (no additional text):
        {
            "original": "the original English text",
            "french": "French translation",
            "german": "German translation",
            "notes": "any translation notes or cultural adaptations made"
        }
        """;

    @Bean
    public ChatClient chatClient(ChatModel chatModel, VectorStore vectorStore) {
        return ChatClient.builder(chatModel)
            .defaultSystem(TRANSLATION_SYSTEM_PROMPT)
            .defaultAdvisors(
                QuestionAnswerAdvisor.builder(vectorStore)
                    .searchRequest(SearchRequest.builder()
                        .topK(5)
                        .similarityThreshold(0.5)
                        .build())
                    .build()
            )
            .build();
    }
}
