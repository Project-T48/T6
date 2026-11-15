package com.projectt48.T6.model.mesh;

import java.io.Serializable;

/**
 * A message of a serverless group ({@code hif.mesh.message}, HiF SANS-SERVEUR.md §3.4), signed by the device key of
 * its author. It travels over the data channels of the members, never through HiF; a member who passes on another's
 * message (catching up) cannot change it.
 *
 * @param group the group
 * @param author the author's account
 * @param seq the number of the message at its author, from 1, one by one (the catching up uses it)
 * @param kind {@value #TEXT}, {@value #NAME} (the creator names the group: the last one wins) or {@value #LEAVE}
 *             (the author leaves the group: the creator takes it out of the charter)
 * @param body the text
 * @param iat date
 */
public record modelMeshMessage(String group, String author, long seq, String kind, String body, long iat)
        implements Serializable {

    public static final String TEXT = "text";
    public static final String NAME = "name";
    public static final String LEAVE = "leave";
}
