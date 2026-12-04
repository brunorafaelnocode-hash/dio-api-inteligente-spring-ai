package one.digitalinnovation.smartapi.service;
import org.springframework.ai.audio.transcription.AudioTranscriptionPrompt;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.*;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class AssistantService {
    private final ChatClient chatClient;
    private final OpenAiAudioTranscriptionModel transcriptionModel;
    private final OpenAiAudioSpeechModel speechModel;

    public AssistantService(ChatClient.Builder builder, OpenAiAudioTranscriptionModel transcriptionModel, OpenAiAudioSpeechModel speechModel) {
        this.chatClient = builder
                .defaultSystem("Voce e uma assistente financeira inteligente. Use registerTransaction e getBudgetSummary.")
                .defaultFunctions("registerTransaction", "getBudgetSummary")
                .build();
        this.transcriptionModel = transcriptionModel;
        this.speechModel = speechModel;
    }

    public String processMessage(String msg) { return chatClient.prompt().user(msg).call().content(); }
    public String transcribeAudio(Resource audio) { return transcriptionModel.call(new AudioTranscriptionPrompt(audio)).getResult().getOutput(); }
    public byte[] synthesizeSpeech(String text) { return speechModel.call(text); }
}
