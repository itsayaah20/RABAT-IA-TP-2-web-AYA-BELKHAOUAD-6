# Utilisation de l'IA

## 1. Erreur "Cannot resolve symbol 'dev'" dans IntelliJ (TP2 Web)

**Problème rencontré :** IntelliJ ne reconnaissait aucune classe LangChain4j
(ChatModel, AiServices...) alors que le projet était écrit.

**Raison de l'utilisation de l'IA :** Je ne comprenais pas pourquoi les dépendances
n'étaient pas prises en compte alors que mon pom.xml les contenait.

**Prompt utilisé :** (copie ici ton message exact : l'erreur collée)

**Réponse de l'IA :** Les deux dépendances étaient dans <dependencyManagement>
au lieu de <dependencies>. Cette section ne déclare que des versions.

**Ce que j'ai appris :** (à écrire avec tes mots : la différence entre
dependencyManagement et dependencies)

## 2. Payara qui ne démarre pas (TP3)

**Problème rencontré :** start-domain restait bloqué 600 secondes.

**Raison de l'utilisation de l'IA :** ...

**Prompt utilisé :** ...

**Réponse de l'IA :** Un ancien processus Payara occupait les ports 8080 et 4848 ;
on l'a trouvé avec netstat et fermé.

**Ce que j'ai appris :** (avec tes mots)
