package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * The full account copy the master gives T8 ({@code hif.copy}, IDENTITY.md §5.3), kept encrypted on the phone for an
 * emergency migration.
 *
 * @param id global identifier
 * @param v account version
 * @param iat date
 * @param account the account
 */
public record modelIdentityCopy(
        String id,
        long v,
        long iat,
        modelIdentityAccount account) implements Serializable {
}
