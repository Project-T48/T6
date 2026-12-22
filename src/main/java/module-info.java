/**
 * T6 — the exchange contract between HiF and its clients.
 *
 * <p>This module only contains what both sides must understand in the same way: the models that circulate and the
 * enumerations that qualify them. Nothing else. No servlet, no Android SDK, no transport: a core that the server and
 * the application can both read without inheriting each other's dependencies.
 *
 * <p>What does not go in, and why:
 * <ul>
 *   <li>{@code modelCommonWs} — two classes of the same name for two different things: session registers
 *       on the server side, image and group caches on the client side. Each keeps its own;</li>
 *   <li>{@code enumLog} — the logging channels belong to the host, not to the contract;</li>
 *   <li>{@code modelCircle} — the two versions have really diverged, to be reconciled before taking it
 *       over.</li>
 * </ul>
 *
 * <p>Java 21: it is the floor of the in-house libraries consumed by both sides.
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
