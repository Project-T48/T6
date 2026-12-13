/**
 * T6 — le contrat d'échange entre HiF et ses clients.
 *
 * <p>Ce module ne contient que ce que les deux côtés doivent comprendre de la même façon : les
 * modèles qui circulent et les énumérations qui les qualifient. Rien d'autre. Pas de servlet, pas
 * de SDK Android, pas de transport : un core que le serveur et l'application peuvent tous deux
 * lire sans hériter des dépendances de l'autre.
 *
 * <p>Ce qui n'y entre pas, et pourquoi :
 * <ul>
 *   <li>{@code modelCommonWs} — deux classes de même nom pour deux choses différentes : registres
 *       de sessions côté serveur, caches d'images et de groupes côté client. Chacun garde la
 *       sienne ;</li>
 *   <li>{@code enumLog} — les canaux de journalisation appartiennent à l'hôte, pas au contrat ;</li>
 *   <li>{@code modelCircle} — les deux versions ont réellement divergé, à réconcilier avant
 *       reprise.</li>
 * </ul>
 *
 * <p>Java 21 : c'est le plancher des bibliothèques maison consommées par les deux côtés.
 */
module com.projectt48.T6 {
    requires transitive org.jspecify;

    exports com.projectt48.T6.model;
    exports com.projectt48.T6.enums;
    exports com.projectt48.T6.model.identity;
    exports com.projectt48.T6.model.mesh;
    exports com.projectt48.T6.model.format;

    // Gson (de)serialises the models by reflection: without this, a client that runs T7 on the module
    // path cannot decode a single event. The module is not required here (T6 needs no JSON library), so
    // the compiler warns that it is unknown: that is expected.
    opens com.projectt48.T6.model to com.google.gson;

    // The identity documents are signed in the form modelUnify gives them, and read back through it.
    opens com.projectt48.T6.model.identity;

    // The serverless groups: signed like the identity documents (modelUnify on HiF), read by Gson in T7.
    opens com.projectt48.T6.model.mesh;

    // The forms of a message (HiF FORMATS.md): inside modelMessageGroup, read by Gson in T7 and HiF.
    opens com.projectt48.T6.model.format;
}
