package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * A circle purchase listed in the account copy (IDENTITY.md §5.3). Each server chooses, by its own setting, whether
 * it takes purchases back after a migration.
 *
 * @param circle the circle identifier
 * @param name the name of the purchase
 * @param value the amount
 */
public record modelIdentityPurchase(
        String circle,
        String name,
        long value) implements Serializable {
}
