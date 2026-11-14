package com.projectt48.T6.enums;

/** When a member who answered an event wants to be reminded of it, as a weak alert (HiF APRES-TESTS.md §1). */
public enum enumEventReminder {
    none(0L),
    /** One hour before the start. */
    hour(3_600_000L),
    /** One day before the start. */
    day(86_400_000L);

    private final long beforeMs;

    enumEventReminder(long beforeMs) {
        this.beforeMs = beforeMs;
    }

    /** How long before the start the reminder goes, in milliseconds; 0 for none. */
    public long beforeMs() {
        return beforeMs;
    }
}
