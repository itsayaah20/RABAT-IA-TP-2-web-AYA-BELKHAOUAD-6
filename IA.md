# Utilisation de l'IA

## 1. Écrire l'application Web (LlmClient, Bb, page JSF)

**Problème rencontré :** Je ne savais pas comment transformer l'application du TP1
pour utiliser LangChain4j (LlmClient, AiServices, mémoire, rôle système).

**Raison de l'utilisation de l'IA :** Je n'ai pas essayé de l'écrire seule dans un temps
raisonnable. J'ai demandé une première version complète du projet.

**Prompt utilisé** :À partir de mon TP1, aide-moi à développer une application Web Java avec LangChain4j et Gemini. Génère le code nécessaire (`pom.xml`, `LlmClient`, `Assistant`, `Bb` et `index.xhtml`) en intégrant AiServices, la mémoire conversationnelle et le rôle système. Explique brièvement comment configurer et lancer le projet sur Payara.

**Réponse de l'IA** : Un projet complet : pom.xml, LlmClient, Assistant, Bb et index.xhtml.

Ce que j'ai appris :AiServices sert à créer automatiquement un assistant IA à partir d'une interface Java (Assistant), en reliant le modèle Gemini à notre application. On garde une mémoire (ChatMemory) pour que l'IA conserve le contexte des 20 derniers messages et puisse suivre le déroulement de la conversation. Le rôle système est ajouté avec SystemMessage.from(systemRole) dans LlmClient, après avoir vidé l'ancienne mémoire, afin de définir le comportement de l'assistant.

## 2. Erreurs « Cannot resolve symbol 'dev' » dans IntelliJ

**Problème rencontré :** IntelliJ ne reconnaissait aucune classe LangChain4j
(ChatMemory, ChatModel, GoogleGenAiChatModel, AiServices...).

**Raison de l'utilisation de l'IA :** Mon pom.xml me semblait correct et je ne
comprenais pas pourquoi les classes n'étaient pas trouvées.

**Prompt utilisé :** La liste d'erreurs collée telle quelle : « Cannot resolve symbol 'dev',
Cannot resolve symbol 'ChatMemory', Cannot resolve symbol 'ChatModel'... »

**Réponse de l'IA :** Les deux dépendances langchain4j étaient dans
<dependencyManagement> au lieu de <dependencies>, donc elles n'étaient pas ajoutées
au projet. Il fallait aussi recharger Maven.

**Ce que j'ai appris :dependencyManagement permet de centraliser la gestion des versions des dépendances, mais ne les ajoute pas réellement au projet. En revanche, dependencies permet d'ajouter réellement les bibliothèques nécessaires à l'application. Dans notre TP, les dépendances LangChain4j devaient être déclarées dans dependencies pour qu'IntelliJ puisse reconnaître leurs classes.
## 3. Lancer l'application sur Payara

**Problème rencontré :** Je ne savais pas comment lancer l'application, et la commande
deploy a échoué avec « File not found : C:\Windows\System32\target\... ».

**Raison de l'utilisation de l'IA :** Je ne savais pas déployer le WAR avec asadmin.

**Prompt utilisé :** « comment je peux lancer tp web ? » puis la sortie de l'erreur de deploy.

**Réponse de l'IA :** Il faut donner le chemin complet du WAR, ou se placer dans le dossier
du projet. Il faut aussi définir GEMINI_KEY dans le terminal avant de lancer Payara.

Ce que j'ai appris :Le chemin relatif a échoué parce que la commande de déploiement a été exécutée depuis C:\Windows\System32 au lieu du dossier du projet. Windows a donc cherché le fichier WAR dans le mauvais emplacement (System32\target). Il fallait utiliser le chemin complet du fichier WAR ou exécuter la commande depuis le dossier du projet.  GEMINI_KEY doit être définie avant le démarrage de Payara, car notre classe LlmClient récupère cette variable avec System.getenv("GEMINI_KEY") lors de son initialisation. Sans cette clé API, l'application déclenche une IllegalStateException et ne peut pas communiquer avec le modèle Gemini.
