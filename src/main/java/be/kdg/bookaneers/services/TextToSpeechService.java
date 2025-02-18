package be.kdg.bookaneers.services;

// Imports the Google Cloud client library

import com.google.cloud.texttospeech.v1.*;
import com.google.protobuf.ByteString;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

@Service
public class TextToSpeechService {
    public String convertTextToSpeech(String text) throws IOException {
        // Instantiates a client
        try (TextToSpeechClient textToSpeechClient = TextToSpeechClient.create()) {
            // Set the text input to be synthesized
            SynthesisInput input = SynthesisInput.newBuilder().setText(text).build();

            VoiceSelectionParams voice =
                    VoiceSelectionParams.newBuilder()
                            .setLanguageCode("nl-BE")
                            .setName("nl-BE-Standard-A")
                            .setSsmlGender(SsmlVoiceGender.FEMALE)
                            .build();

            AudioConfig audioConfig =
                    AudioConfig.newBuilder()
                            .setAudioEncoding(AudioEncoding.MP3)
                            .setSpeakingRate(0.8)
                            .build();

            SynthesizeSpeechResponse response =
                    textToSpeechClient.synthesizeSpeech(input, voice, audioConfig);

            // Get the audio contents from the response
            ByteString audioContents = response.getAudioContent();

            String filepath = "src/main/resources/audio/tts.mp3";

            // Write the response to the output file.
            try (OutputStream out = new FileOutputStream(filepath)) {
                out.write(audioContents.toByteArray());
            }

            return filepath;
        }
    }
}
