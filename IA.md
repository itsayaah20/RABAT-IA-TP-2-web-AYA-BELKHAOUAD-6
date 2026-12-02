# Utilisation de l'IA — TP 2 LangChain4j (partie Web)

**Étudiante :** Aya Belkhaouad
**TP :** TP 2 – LangChain4j, application Web (chat avec Gemini)
**Dépôt GitHub :** https://github.com/itsayaah20/RABAT-IA-TP-2-web-AYA-BELKHAOUAD-6

> Ce fichier déclare comment j'ai utilisé des outils d'IA pour réaliser ce TP, conformément aux consignes du cours.
> **À relire et à compléter honnêtement avant de le committer** : adaptez chaque section à ce que vous avez réellement fait.

---

## 1. Outils d'IA utilisés

- **[À COMPLÉTER]** l'outil (ou les outils) que vous avez utilisé pendant que vous **écriviez** le code.
  Exemples possibles : ChatGPT, Gemini, Claude, GitHub Copilot, aucun…
- **Claude (Claude Code)** — utilisé **après** l'écriture du code, pour vérifier et tester le projet (voir section 3).

*(Supprimez les lignes qui ne correspondent pas à votre cas.)*

## 2. Pour quoi j'ai utilisé l'IA

Décrivez les usages réels. Exemples à adapter / cocher :

- [ ] Comprendre une notion (service IA LangChain4j, `AiServices`, `ChatMemory`, portée CDI…)
- [ ] M'aider à écrire une partie du code (préciser laquelle : `LlmClient`, backing bean `Bb`, page JSF…)
- [ ] Déboguer une erreur (préciser l'erreur)
- [ ] Vérifier que le projet est complet par rapport au sujet
- [ ] Tester que l'application compile et que l'appel au LLM fonctionne
- [ ] Autre : **[À COMPLÉTER]**

## 3. Détail de ce qui a été fait avec l'IA (session de vérification)

Avec **Claude Code**, j'ai fait vérifier et tester le projet déjà écrit :

- Vérification de la conformité au sujet (page JSF, backing bean `@ViewScoped`, `LlmClient` `@Dependent` + `Serializable`, interface `Assistant`, dépendances PrimeFaces et LangChain4j/Gemini, `web.xml` démarrant sur la page JSF).
- Compilation et packaging du projet : `mvn clean package` → **BUILD SUCCESS**, génération du WAR.
- Test réel de l'appel au LLM avec le rôle « Traducteur » et le message « bonjour » → réponse « hello » (le rôle système est bien pris en compte).

## 4. Exemples de prompts que j'ai posés

1. « **[À COMPLÉTER]** » — *(un prompt réel que vous avez tapé)*
2. « **[À COMPLÉTER]** »
3. « Vérifie si ma partie Web du TP2 est terminée par rapport au sujet du prof. »

## 5. Ce que j'ai fait / vérifié moi-même

- J'ai **écrit / compris** le code avant de le rendre (je peux l'expliquer).
- J'ai **relu et vérifié** les réponses de l'IA au lieu de les copier aveuglément.
- Points que j'ai validés moi-même : **[À COMPLÉTER — ex. le choix des rôles système, la logique de `envoyer()`, la configuration de la mémoire…]**
- Limites / ce que l'IA n'a pas fait : **[À COMPLÉTER — ex. l'IA n'a pas écrit le code à ma place, je l'ai testée en local, etc.]**

---

*Déclaration faite dans un but de transparence sur l'usage de l'IA dans ce travail.*
