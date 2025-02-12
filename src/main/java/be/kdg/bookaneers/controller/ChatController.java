package be.kdg.bookaneers.controller;

import dev.langchain4j.model.chat.ChatLanguageModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final ChatLanguageModel chatLanguageModel;

    private static final String GENERAL_CONTEXT = "Het lees niveau van de leerlingen is AVI-start. " +
            "Zoek de 2 makkelijkste synoniemen en toon exact deze 2 synoniemen en niets anders. " +
            "Als output van jou antwoord wil ik enkel de 2 synoniemen met een komma ertussen." +
            "Dus geen andere woorden of zinnen, bijvoorbeeld het woord is Waterfles, met synoniemen : Drinkenbus en fles, dan wil ik dit als output: Drinkenbus, fles ." +
            " De synoniemen van het volgende woord: ";

    @Autowired
    public ChatController(ChatLanguageModel chatLanguageModel) {
        this.chatLanguageModel = chatLanguageModel;
    }

    @PostMapping("/synonym")
    public String synonym(@RequestBody String systemMessage) {
        String context = GENERAL_CONTEXT + "\n" + "System: " + systemMessage;
        return chatLanguageModel.generate(context + "\nAI:");
    }
}
