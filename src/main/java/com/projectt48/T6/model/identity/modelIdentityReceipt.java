package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * The future master's receipt for an export ({@code hif.migration.receipt}, IDENTITY.md §5.4).
 *
 * @param id global identifier
 * @param aud address of the current master
 * @param export digest of the export
 * @param code the code the current master gave the user
 * @param iat date
 */
public record modelIdentityReceipt(
        String id,
        String aud,
        String export,
        String code,
        long iat) implements Serializable {
}
