/**
 * Copie dans le presse-papiers le contenu du textarea dont l'id est donné.
 * Si le bouton cliqué est fourni, son texte devient brièvement "Copié ✓" pour confirmer l'action.
 */
function copierTexte(idElement, bouton) {
    var element = document.getElementById(idElement);
    if (!element) {
        return;
    }

    var confirmer = function () {
        if (!bouton) {
            return;
        }
        var texteInitial = bouton.dataset.texteInitial || bouton.textContent;
        bouton.dataset.texteInitial = texteInitial;
        bouton.textContent = "Copié ✓";
        bouton.classList.add("copie");
        setTimeout(function () {
            bouton.textContent = texteInitial;
            bouton.classList.remove("copie");
        }, 1500);
    };

    if (navigator.clipboard) {
        navigator.clipboard.writeText(element.value).then(confirmer);
    } else {
        // Solution de secours pour les anciens navigateurs
        element.select();
        document.execCommand("copy");
        confirmer();
    }
}

document.addEventListener("DOMContentLoaded", function () {
    // La conversation défile automatiquement jusqu'au dernier message
    var conversation = document.getElementById("form:conversation");
    if (conversation) {
        conversation.scrollTop = conversation.scrollHeight;
    }

    // Ctrl+Entrée dans la question : même effet que le bouton "Envoyer"
    var question = document.getElementById("form:question");
    var envoyer = document.getElementById("form:envoyer");
    if (question && envoyer) {
        question.addEventListener("keydown", function (evenement) {
            if (evenement.ctrlKey && evenement.key === "Enter") {
                evenement.preventDefault();
                envoyer.click();
            }
        });
    }
});
