package be.kdg.bookaneers.chatmodel.fietje;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FietjeApiConfiguration {

    @Bean
    ChatLanguageModel fietjeChatLanguageModel() {
        return OpenAiChatModel.builder()
                .baseUrl("http://localhost:1234/v1")
                .apiKey("NULL")
                .modelName("llama-3-8b-gpt-4o-ru1.0")
                .logRequests(true)
                .logResponses(true)
                .build();
    }
}