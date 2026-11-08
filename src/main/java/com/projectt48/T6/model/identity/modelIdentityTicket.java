package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * An entry ticket ({@code hif.ticket}, IDENTITY.md §5.2): one secondary, one use, one minute.
 *
 * @param id global identifier
 * @param aud address of the secondary
 * @param jti 16 random bytes, base64url
 * @param card digest of the public card presented with it
 * @param iat date
 * @param exp iat + 60 000
 */
public record modelIdentityTicket(
        String id,
        String aud,
        String jti,
        String card,
        long iat,
        long exp) implements Serializable {
}
