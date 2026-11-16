package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * An item the identity owns, carried by the public card (IDENTITY.md §5.1; owner of HiF, 2026-11-16): bought on the
 * master, in one of its circles. A secondary uses it only if its own circle of that id offers it: an instance may
 * change its circles, so an item bought in a circle is not necessarily usable in the circle of another instance.
 *
 * @param circle the circle the item was bought in
 * @param item   the item, a name of {@code enumRefCircleCommon} (timeDisplay, sizeExtraUser, numberExtraUser,
 *               numberUserConvers)
 */
public record modelIdentityPossession(
        String circle,
        String item) implements Serializable {
}
