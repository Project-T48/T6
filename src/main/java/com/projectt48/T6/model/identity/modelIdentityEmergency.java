package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * Emergency migration ({@code hif.emergency}, IDENTITY.md §4): signed by the new master, which names itself.
 *
 * @param id global identifier
 * @param v new version
 * @param prev digest of the previous link
 * @param origin address of the new master
 * @param key its public key, base64url
 * @param iat date
 * @param basis digest of the most recent public card the new master relies on
 */
public record modelIdentityEmergency(
        String id,
        long v,
        String prev,
        String origin,
        String key,
        long iat,
        String basis) implements Serializable {
}
