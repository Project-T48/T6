package com.projectt48.T6.enums;

/**
 * How long a position shared in a group stays shown (HiF APRES-TESTS.md §1, owner 2026-11-14: a position once, or
 * followed for 15 minutes, 1 hour or 8 hours, kept in memory only). A followed position is sent again as the phone
 * moves until the end; a position sent once stays shown for an hour so that the members who open the map later see it.
 */
public enum enumPositionSharing {
    once(60L * 60_000L, false),
    minutes15(15L * 60_000L, true),
    hour1(60L * 60_000L, true),
    hours8(8L * 60L * 60_000L, true);

    private final long durationMs;
    private final boolean followed;

    enumPositionSharing(long durationMs, boolean followed) {
        this.durationMs = durationMs;
        this.followed = followed;
    }

    /** How long the position stays shown after the sharing starts. */
    public long durationMs() {
        return durationMs;
    }

    /** Is the position sent again as the phone moves? */
    public boolean followed() {
        return followed;
    }

    /** The mode of this name, or {@code null}. */
    public static enumPositionSharing of(String name) {
        if (name == null) return null;
        for (enumPositionSharing mode : values()) {
            if (mode.name().equals(name.strip())) return mode;
        }
        return null;
    }
}
