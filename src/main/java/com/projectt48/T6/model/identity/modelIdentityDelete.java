package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * Order to delete an identity from a server ({@code hif.delete}, IDENTITY.md §5.5).
 *
 * @param id global identifier
 * @param v account version
 * @param iat date
 */
public record modelIdentityDelete(
        String id,
        long v,
        long iat) implements Serializable {
}
