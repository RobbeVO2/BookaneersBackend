package be.kdg.bookaneers.services;

import dev.langchain4j.model.chat.ChatLanguageModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


@Service
public class ChatService {

    private final ChatLanguageModel chatLanguageModel;

    private static final String GENERAL_CONTEXT = """
                                                  Je geeft synoniemen voor een gegeven woord.
                                                  Je geeft exact 2 synoniemen van het gegeven woord.
                                                  Geef de synoniemen op deze manier : "synoniem1, synoniem2"
                                                  de synoniemen moeten makkelijke woorden zijn.
                                                  de synoniemen zijn makkelijke woorden.
                                                  het gegeven woord is geen synoniem van het gegeven woord.
                                                  """;

    @Autowired
    public ChatService(ChatLanguageModel chatLanguageModel) {
        this.chatLanguageModel = chatLanguageModel;
    }

    public String synonym(String systemMessage) {
        String context = GENERAL_CONTEXT + "\n" + "System: " + systemMessage;
        Pattern pattern = Pattern.compile("\\b\\w+, \\w+\\b");
        ExecutorService executor = Executors.newFixedThreadPool(3);

        while (true) {
            CountDownLatch latch = new CountDownLatch(3);
            ConcurrentLinkedQueue<String> results = new ConcurrentLinkedQueue<>();

            for (int i = 0; i < 3; i++) {
                executor.submit(() -> {
                    try {
                        String reply = chatLanguageModel.chat(context + "\nAI:");
                        if (pattern.matcher(reply).find()) {
                            results.add(reply);
                        }
                    } finally {
                        latch.countDown();
                    }
                });
            }

            try {
                latch.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            if (!results.isEmpty()) {
                Matcher matcher = pattern.matcher(results.poll());
                if (matcher.find()) {
                    executor.shutdown();
                    return matcher.group();
                }
            }
        }
    }
}
