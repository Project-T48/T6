package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * A server announces its next signing key ({@code hif.server.rotation}, IDENTITY.md §2), signed by the previous one.
 *
 * @param origin address of the server
 * @param from kid of the previous key
 * @param key next public key, base64url
 * @param iat date
 */
public record modelIdentityRotation(
        String origin,
        String from,
        String key,
        long iat) implements Serializable {
}
