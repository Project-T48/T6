package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * The current master's export for a normal migration ({@code hif.migration.export}, IDENTITY.md §5.4).
 *
 * @param id global identifier
 * @param aud address of the future master
 * @param token digest of the future master's migration token
 * @param v account version
 * @param account the account, as in the copy
 * @param iat date
 */
public record modelIdentityExport(
        String id,
        String aud,
        String token,
        long v,
        modelIdentityAccount account,
        long iat) implements Serializable {
}
