package com.projectt48.T6.model;

import java.io.Serializable;

/**
 * A position shared in a group (HiF APRES-TESTS.md §1, owner 2026-11-14: seen by all the members of the group, kept in
 * HiF's memory only, never written to a base). The body of the alert {@code position} and the rows of
 * {@code selectSharedPositions}.
 *
 * @param idGroup   the group
 * @param idUser    who shares it
 * @param latitude  where, in degrees
 * @param longitude where, in degrees
 * @param accuracy  the radius of the fix in metres, 0 when unknown
 * @param at        when HiF received it, in milliseconds since the epoch
 * @param until     when it stops being shown
 * @param mode      the name of its {@code enumPositionSharing}
 * @param stopped   the member stopped sharing: the position is no longer shown (alert only)
 */
public record modelSharedPosition(String idGroup, String idUser, double latitude, double longitude, float accuracy,
                                  long at, long until, String mode, boolean stopped) implements Serializable {

    /** Is it still shown at this time? */
    public boolean shownAt(long now) {
        return !stopped && until > now;
    }
}
