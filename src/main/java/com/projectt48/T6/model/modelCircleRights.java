package com.projectt48.T6.model;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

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
 * @param costs             what this account's actions cost it now, in points (HiF 2.0.0-beta-19, APRES-TESTS.md
 *                          §10: the price divided by the weight of its circle): {@code vote}, {@code place} (one
 *                          survey participant), {@code report_user}, {@code report_group}, {@code report_media},
 *                          {@code complex_content} (the right below) and {@code event} (one event, HiF beta-24);
 *                          empty from an older HiF
 * @param complexContent    the account bought the right to create complex contents: events and surveys (HiF
 *                          APRES-TESTS.md §1, owner's answers of 2026-11-14); false from an older HiF
 * @param liveConnections   how many secondary HiF servers this account may follow in real time (WebSocket), from the
 *                          item bought in its circles (owner, 2026-11-17); 0 from an older HiF
 * @param space             its rights in its own personal space, those of the Masters whatever its circle (owner,
 *                          2026-12-23, HiF 2.0.0-beta-151); {@code null} inside these, and from an older HiF
 */
public record modelCircleRights(String idCircle, int lawLevel, boolean master, boolean fallen, long timeDisplay,
                                int sizeExtraUser, int numberExtraUser, int numberUserConvers, List<String> rewards,
                                Map<String, Double> costs, boolean complexContent, int liveConnections,
                                modelCircleRights space)
        implements Serializable {

    /** The rights without those in its own space (a HiF before beta-151). */
    public modelCircleRights(String idCircle, int lawLevel, boolean master, boolean fallen, long timeDisplay,
                             int sizeExtraUser, int numberExtraUser, int numberUserConvers, List<String> rewards,
                             Map<String, Double> costs, boolean complexContent, int liveConnections) {
        this(idCircle, lawLevel, master, fallen, timeDisplay, sizeExtraUser, numberExtraUser, numberUserConvers, rewards,
                costs, complexContent, liveConnections, null);
    }

    /** The rights without the real-time connections (a HiF before beta-59). */
    public modelCircleRights(String idCircle, int lawLevel, boolean master, boolean fallen, long timeDisplay,
                             int sizeExtraUser, int numberExtraUser, int numberUserConvers, List<String> rewards,
                             Map<String, Double> costs, boolean complexContent) {
        this(idCircle, lawLevel, master, fallen, timeDisplay, sizeExtraUser, numberExtraUser, numberUserConvers, rewards,
                costs, complexContent, 0);
    }

    /** The rights without the complex contents (a HiF before beta-24). */
    public modelCircleRights(String idCircle, int lawLevel, boolean master, boolean fallen, long timeDisplay,
                             int sizeExtraUser, int numberExtraUser, int numberUserConvers, List<String> rewards,
                             Map<String, Double> costs) {
        this(idCircle, lawLevel, master, fallen, timeDisplay, sizeExtraUser, numberExtraUser, numberUserConvers, rewards,
                costs, false);
    }

    /** The rights without costs (an older HiF). */
    public modelCircleRights(String idCircle, int lawLevel, boolean master, boolean fallen, long timeDisplay,
                             int sizeExtraUser, int numberExtraUser, int numberUserConvers, List<String> rewards) {
        this(idCircle, lawLevel, master, fallen, timeDisplay, sizeExtraUser, numberExtraUser, numberUserConvers, rewards,
                Map.of());
    }

    /** What this action costs, or -1 when the server did not say (an older HiF). */
    public double cost(String action) {
        final Double cost = costs == null || action == null ? null : costs.get(action);
        return cost == null ? -1 : cost;
    }

    /** True if the circle held grants this reward. */
    public boolean grants(String reward) {
        return rewards != null && reward != null && rewards.contains(reward);
    }
}
