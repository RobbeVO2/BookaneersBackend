package com.example.bookaneers.chatmodel.fietje;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class FietjeApiConfiguration {

    @Profile({"small"})
    @Bean
    ChatLanguageModel fietjeChatLanguageModel() {
        return OllamaChatModel.builder()
                .baseUrl("http://localhost:11434/")
                .modelName("fietje-2b-chat")
                .logRequests(true)
                .logResponses(true)
                .build();
    }
}

