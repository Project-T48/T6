package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * An item bought, listed in the account copy (IDENTITY.md §5.3, POINTS-V2.md §6). Each server chooses, by its own
 * setting, whether it takes purchases back after a migration.
 *
 * @param circle the circle the item was bought in
 * @param item   the item, a name of {@code enumRefCircleCommon} (timeDisplay, sizeExtraUser, numberExtraUser,
 *               numberUserConvers)
 * @param price  the points spent
 */
public record modelIdentityPurchase(
        String circle,
        String item,
        double price) implements Serializable {
}
