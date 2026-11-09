package com.projectt48.T6.model;

import java.io.Serializable;
import java.util.List;

/**
 * What the circle an account holds and the items it bought give it, as computed by HiF (POINTS-V2.md §6). HiF is the
 * only source of these values: a client reads and shows them, it never recomputes them from circles and purchases.
 *
 * @param idCircle          the circle held (computed from the points, never stored)
 * @param lawLevel          the law level of that circle
 * @param master            the account is a Master: it holds the Masters' circle with its values and buys nothing
 * @param fallen            the account has fallen: it holds the fallen circle with its values and buys nothing
 * @param timeDisplay       how long a message stays displayed, in milliseconds
 * @param sizeExtraUser     the size limit of a media, in megabytes
 * @param numberExtraUser   how many media a message may carry
 * @param numberUserConvers how many users a private conversation may hold
 * @param rewards           the rewards of the circle held, cumulated with those below (names of the HiF enum
 *                          {@code Circles.Reward}: imageMedia, sonMedia, videoMedia, modifMessage, createProtectedGroup,
 *                          createPrivateGroup)
 */
public record modelCircleRights(String idCircle, int lawLevel, boolean master, boolean fallen, long timeDisplay,
                                int sizeExtraUser, int numberExtraUser, int numberUserConvers, List<String> rewards)
        implements Serializable {

    /** True if the circle held grants this reward. */
    public boolean grants(String reward) {
        return rewards != null && reward != null && rewards.contains(reward);
    }
}
