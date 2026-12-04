package one.digitalinnovation.smartapi.controller;
import one.digitalinnovation.smartapi.dto.*;
import one.digitalinnovation.smartapi.model.Transaction;
import one.digitalinnovation.smartapi.repository.TransactionRepository;
import one.digitalinnovation.smartapi.service.AssistantService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionRepository repo;
    private final AssistantService assistant;

    public TransactionController(TransactionRepository repo, AssistantService assistant) {
        this.repo = repo; this.assistant = assistant;
    }

    @GetMapping public List<Transaction> listAll() { return repo.findAll(); }
    @PostMapping public Transaction create(@RequestBody Transaction tx) { return repo.save(tx); }

    @PostMapping("/chat")
    public AssistantResponse chat(@RequestBody ChatRequest req) {
        return new AssistantResponse(req.message(), assistant.processMessage(req.message()));
    }

    @PostMapping(value = "/transcribe", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public AssistantResponse transcribe(@RequestParam("file") MultipartFile file) {
        String text = assistant.transcribeAudio(file.getResource());
        return new AssistantResponse(text, assistant.processMessage(text));
    }

    @PostMapping(value = "/speech", produces = "audio/mpeg")
    public ResponseEntity<byte[]> speech(@RequestBody ChatRequest req) {
        byte[] audio = assistant.synthesizeSpeech(assistant.processMessage(req.message()));
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"response.mp3\"").body(audio);
    }
}
