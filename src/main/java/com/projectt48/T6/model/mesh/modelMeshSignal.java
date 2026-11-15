package com.projectt48.T6.model.mesh;

import java.io.Serializable;

/**
 * The putting in contact of two members of a serverless group, carried by the stream of HiF (flag
 * {@code meshSignalWs}, HiF SANS-SERVEUR.md §4). HiF checks the charter, fills {@code from} with the account of the
 * session and passes the signal on; it keeps nothing.
 *
 * @param charter the charter of the group, a compact JWS
 * @param from the sending account, set by HiF (ignored when a client sends it)
 * @param to the addressee
 * @param kind one of the constants below
 * @param body what the kind carries: a WebRTC description or candidate, opaque to HiF; empty for the others
 */
public record modelMeshSignal(String charter, String from, String to, String kind, String body) implements Serializable {

    /** The creator sends the charter that includes the invitee. */
    public static final String INVITE = "invite";
    /** The invitee joins. */
    public static final String ACCEPT = "accept";
    /** The invitee does not join. */
    public static final String DECLINE = "decline";
    /** A member who arrives tells each of the others. */
    public static final String KNOCK = "knock";
    public static final String OFFER = "offer";
    public static final String ANSWER = "answer";
    public static final String CANDIDATE = "candidate";
    /** The link ends. */
    public static final String BYE = "bye";
    /** From HiF to the sender: the addressee is not on the stream now. */
    public static final String ABSENT = "absent";
    /** From HiF to the sender: the charter or the rights refuse this contact; {@code body} says why. */
    public static final String REFUSED = "refused";
}
