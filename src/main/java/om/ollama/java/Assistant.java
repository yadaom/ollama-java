package om.ollama.java;

import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService
public interface Assistant {

    @UserMessage("Say 'hello world' using a 4 line poem.")
    String greeting();
}