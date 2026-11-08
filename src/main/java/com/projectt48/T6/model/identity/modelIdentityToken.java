package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * A migration token from the future master ({@code hif.migration.token}, IDENTITY.md §5.4).
 *
 * @param id global identifier
 * @param origin address of the future master
 * @param key its public key, base64url
 * @param jti 16 random bytes, base64url
 * @param iat date
 * @param exp iat + 15 minutes
 */
public record modelIdentityToken(
        String id,
        String origin,
        String key,
        String jti,
        long iat,
        long exp) implements Serializable {
}
