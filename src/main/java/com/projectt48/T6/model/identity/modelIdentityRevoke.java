package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * Order to close the sessions of an identity ({@code hif.revoke}, IDENTITY.md §5.5).
 *
 * @param id global identifier
 * @param v account version
 * @param before sessions opened before this date are closed
 * @param iat date
 */
public record modelIdentityRevoke(
        String id,
        long v,
        long before,
        long iat) implements Serializable {
}
