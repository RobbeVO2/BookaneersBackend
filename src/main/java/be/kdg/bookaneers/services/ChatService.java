package be.kdg.bookaneers.services;

import dev.langchain4j.model.chat.ChatLanguageModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


@Service
public class ChatService {

    private final ChatLanguageModel chatLanguageModel;

    private static final String GENERAL_CONTEXT = "Je geeft synoniemen voor een gegeven woord.\n" +
            "Je geeft exact 2 synoniemen van het gegeven woord.\n" +
            "Geef de synoniemen op deze manier : \"synoniem1, synoniem2\".\n" +
            "de synoniemen moeten makkelijke woorden zijn.\n" +
            "de synoniemen zijn makkelijke woorden.\n" +
            "het gegeven woord is geen synoniem van het gegeven woord.";

    @Autowired
    public ChatService(ChatLanguageModel chatLanguageModel) {
        this.chatLanguageModel = chatLanguageModel;}

    public String synonym(String systemMessage) {
        String context = GENERAL_CONTEXT + "\n" + "System: " + systemMessage;
        String response;
        Pattern pattern = Pattern.compile("\\b\\w+, \\w+\\b");
        Matcher matcher;

        do {
            response = chatLanguageModel.chat(context + "\nAI:");
            matcher = pattern.matcher(response);
        } while (!matcher.find());

        return matcher.group();
    }
}
