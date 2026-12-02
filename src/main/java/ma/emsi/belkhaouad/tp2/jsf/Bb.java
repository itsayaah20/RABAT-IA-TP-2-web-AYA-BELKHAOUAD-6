package ma.emsi.belkhaouad.tp2.jsf;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.model.SelectItem;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import ma.emsi.belkhaouad.tp2.llm.LlmClient;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Backing bean de la page index.xhtml.
 * Portée view : l'instance est conservée tant que l'utilisateur reste sur la même vue,
 * ce qui permet de garder la conversation entre plusieurs requêtes POST.
 */
@Named
@ViewScoped
public class Bb implements Serializable {

    /** Clé du rôle système choisi par l'utilisateur. */
    private String roleSysteme;

    /** Une fois la première question envoyée, le rôle ne peut plus être changé. */
    private boolean roleSystemeChangeable = true;

    private String question;
    private String reponse;
    private StringBuilder conversation = new StringBuilder();

    /** Liste des rôles proposés, construite à la première demande. */
    private List<SelectItem> listeRolesSysteme;

    /** Rôles système : clé -> texte envoyé au LLM. */
    private static final Map<String, String> TEXTES_ROLES = new LinkedHashMap<>();

    static {
        TEXTES_ROLES.put("assistant",
                "You are a helpful assistant. Answer in the language used by the user.");
        TEXTES_ROLES.put("traducteur",
                "Tu es un traducteur français-anglais. Si le message est en français, traduis-le en anglais ; "
                        + "s'il est en anglais, traduis-le en français. Réponds uniquement par la traduction.");
        TEXTES_ROLES.put("guide",
                "Tu es un guide touristique. Quand l'utilisateur te donne un lieu, présente brièvement "
                        + "les principaux endroits à visiter, en français.");
        // TODO bonus : ajoutez ici votre propre rôle système original (et son libellé dans getListeRolesSysteme).
    }

    @Inject
    private LlmClient llmClient;

    public Bb() {
    }

    public String getRoleSysteme() {
        return roleSysteme;
    }

    public void setRoleSysteme(String roleSysteme) {
        this.roleSysteme = roleSysteme;
    }

    public boolean isRoleSystemeChangeable() {
        return roleSystemeChangeable;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getReponse() {
        return reponse;
    }

    public void setReponse(String reponse) {
        this.reponse = reponse;
    }

    public String getConversation() {
        return conversation.toString();
    }

    public void setConversation(String conversation) {
        this.conversation = new StringBuilder(conversation);
    }

    /**
     * Envoie la question au LLM.
     * Retourne null pour rester sur la même page et dans la même vue (même instance du bean).
     */
    public String envoyer() {
        FacesContext facesContext = FacesContext.getCurrentInstance();
        if (question == null || question.isBlank()) {
            facesContext.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Texte question vide", "Il manque le texte de la question"));
            return null;
        }
        if (roleSysteme == null || roleSysteme.isBlank()) {
            facesContext.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Rôle de l'API manquant", "Choisissez d'abord un rôle pour l'API"));
            return null;
        }
        // Début de conversation : on transmet le rôle système (texte complet) à LlmClient.
        if (this.roleSystemeChangeable) {
            llmClient.setSystemRole(TEXTES_ROLES.getOrDefault(roleSysteme, TEXTES_ROLES.get("assistant")));
        }
        try {
            this.reponse = llmClient.envoyerRequete(question);
            // Après la première question réussie, on ne peut plus changer le rôle.
            this.roleSystemeChangeable = false;
            afficherConversation();
        } catch (Exception e) {
            this.reponse = "Erreur : " + e.getMessage();
            FacesMessage message =
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Problème de connexion avec l'API du LLM",
                            "Problème de connexion avec l'API du LLM" + e.getMessage() + "\n"
                                    + Arrays.toString(e.getStackTrace()));
            facesContext.addMessage(null, message);
        }
        return null;
    }

    /**
     * Démarre un nouveau chat.
     * Retourner une valeur non null (ici "index") fait terminer la portée view :
     * JSF crée une nouvelle instance du bean (et de LlmClient), donc tout est réinitialisé.
     */
    public String nouveauChat() {
        return "index";
    }

    private void afficherConversation() {
        this.conversation.append("== User:\n").append(question)
                .append("\n== Serveur:\n").append(reponse).append("\n");
    }

    public List<SelectItem> getListeRolesSysteme() {
        if (this.listeRolesSysteme == null) {
            this.listeRolesSysteme = new ArrayList<>();
            this.listeRolesSysteme.add(new SelectItem("assistant", "Assistant"));
            this.listeRolesSysteme.add(new SelectItem("traducteur", "Traducteur français-anglais"));
            this.listeRolesSysteme.add(new SelectItem("guide", "Guide touristique"));
        }
        return this.listeRolesSysteme;
    }
}
