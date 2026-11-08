package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * Normal migration ({@code hif.move}, IDENTITY.md §4): signed by the leaving master, it names the new one.
 *
 * @param id global identifier
 * @param v new version
 * @param prev digest of the previous link
 * @param origin address of the new master
 * @param key its public key, base64url
 * @param iat date
 */
public record modelIdentityMove(
        String id,
        long v,
        String prev,
        String origin,
        String key,
        long iat) implements Serializable {
}
