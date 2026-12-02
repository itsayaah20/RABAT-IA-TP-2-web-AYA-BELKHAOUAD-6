package ma.emsi.belkhaouad.tp2.llm;

import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.enterprise.context.Dependent;

import java.io.Serializable;

@Dependent
public class LlmClient implements Serializable {

    /** Role systeme choisi par l'utilisateur. */
    private String systemRole;

    private Assistant assistant;
    private ChatMemory chatMemory;

    public LlmClient() {
        String cle = System.getenv("GEMINI_KEY");
        if (cle == null || cle.isBlank()) {
            throw new IllegalStateException("La variable d'environnement GEMINI_KEY n'est pas définie.");
        }
        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        this.chatMemory = MessageWindowChatMemory.withMaxMessages(20);
        this.assistant = AiServices.builder(Assistant.class)
                .chatModel(model)
                .chatMemory(chatMemory)
                .build();
    }

    /**
     * Change le role systeme : la memoire est videe puis le role y est ajoute
     * comme SystemMessage pour que le LLM en tienne compte.
     */
    public void setSystemRole(String systemRole) {
        this.systemRole = systemRole;
        chatMemory.clear();
        chatMemory.add(SystemMessage.from(systemRole));
    }

    public String getSystemRole() {
        return systemRole;
    }

    /** Envoie la question au LLM et retourne sa reponse. */
    public String envoyerRequete(String prompt) {
        return assistant.chat(prompt);
    }
}
