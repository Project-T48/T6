package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * The consent of a device to an emergency migration ({@code hif.consent}, IDENTITY.md §5.7; owner of HiF, 2026-11-22):
 * signed by the key of a device the basis card lists, it names the new master. The emergency link carries it, so that
 * any server verifies the emergency alone.
 *
 * @param id global identifier
 * @param v the version the new master signs (the version of the basis card plus one)
 * @param origin address of the new master
 * @param key its public key, base64url
 * @param basis digest of the card the new master relies on
 * @param iat date; accepted for 10 minutes
 * @param jti 16 random bytes, base64url; refused if it comes back
 */
public record modelIdentityConsent(
        String id,
        long v,
        String origin,
        String key,
        String basis,
        long iat,
        String jti) implements Serializable {
}
