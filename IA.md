# Utilisation de l'IA

## 1. Écrire l'application Web (LlmClient, Bb, page JSF)

**Problème rencontré :** Je ne savais pas comment transformer l'application du TP1
pour utiliser LangChain4j (LlmClient, AiServices, mémoire, rôle système).

**Raison de l'utilisation de l'IA :** Je n'ai pas essayé de l'écrire seule dans un temps
raisonnable. J'ai demandé une première version complète du projet.

**Prompt utilisé :** (copie ici ton vrai message de demande pour le TP2 Web)

**Réponse de l'IA :** Un projet complet : pom.xml, LlmClient, Assistant, Bb et index.xhtml.

**Ce que j'ai appris :** (à écrire avec tes mots : à quoi sert AiServices, pourquoi la mémoire,
comment le rôle système est ajouté)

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

**Ce que j'ai appris :** (avec tes mots : la différence entre dependencyManagement et dependencies)

## 3. Lancer l'application sur Payara

**Problème rencontré :** Je ne savais pas comment lancer l'application, et la commande
deploy a échoué avec « File not found : C:\Windows\System32\target\... ».

**Raison de l'utilisation de l'IA :** Je ne savais pas déployer le WAR avec asadmin.

**Prompt utilisé :** « comment je peux lancer tp web ? » puis la sortie de l'erreur de deploy.

**Réponse de l'IA :** Il faut donner le chemin complet du WAR, ou se placer dans le dossier
du projet. Il faut aussi définir GEMINI_KEY dans le terminal avant de lancer Payara.

**Ce que j'ai appris :** (avec tes mots)
