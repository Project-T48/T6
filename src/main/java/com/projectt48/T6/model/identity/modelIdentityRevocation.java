package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * A server revokes one of its keys ({@code hif.server.revocation}, IDENTITY.md §2).
 *
 * @param origin address of the server
 * @param kid revoked key
 * @param iat date
 * @param reason why, for the logs
 */
public record modelIdentityRevocation(
        String origin,
        String kid,
        long iat,
        String reason) implements Serializable {
}
