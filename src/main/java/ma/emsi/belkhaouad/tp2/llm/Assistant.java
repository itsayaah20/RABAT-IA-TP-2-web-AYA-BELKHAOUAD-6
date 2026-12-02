package ma.emsi.belkhaouad.tp2.llm;

/** Interaction avec le LLM : une question, une reponse. Implementee par LangChain4j (AiServices). */
public interface Assistant {
    String chat(String prompt);
}
