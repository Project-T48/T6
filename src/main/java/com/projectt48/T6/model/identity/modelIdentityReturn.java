package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * Return to the former master ({@code hif.return}, IDENTITY.md §4, V13): it names itself and revokes older sessions.
 *
 * @param id global identifier
 * @param v new version
 * @param prev digest of the previous link
 * @param origin address of the former master
 * @param key its public key, base64url
 * @param iat date
 * @param revokeBefore sessions opened before this date are closed
 */
public record modelIdentityReturn(
        String id,
        long v,
        String prev,
        String origin,
        String key,
        long iat,
        long revokeBefore) implements Serializable {
}
