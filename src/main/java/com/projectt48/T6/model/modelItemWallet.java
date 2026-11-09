package com.projectt48.T6.model;

import java.io.Serializable;

/**
 * What an account can spend on circle items (POINTS-V2.md §6): its points minus the threshold of the circle it holds
 * minus everything it has ever spent. Buying never takes points away, so the circle never drops because of a purchase.
 *
 * @param points    the points of the account, two decimals, may be negative
 * @param threshold the entry threshold of the circle held
 * @param spent     everything spent so far, suspended items included
 * @param spendable what the next purchase may cost at most
 * @param canBuy    false for a Master or a fallen account, which buy nothing
 */
public record modelItemWallet(double points, double threshold, double spent, double spendable, boolean canBuy)
        implements Serializable {
}
