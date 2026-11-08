package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * A secondary confirms an emergency migration ({@code hif.countersign}, IDENTITY.md §4, V14).
 *
 * @param id global identifier
 * @param link digest of the emergency link
 * @param origin address of the secondary
 * @param iat date
 */
public record modelIdentityCountersign(
        String id,
        String link,
        String origin,
        long iat) implements Serializable {
}
