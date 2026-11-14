package com.projectt48.T6.enums;

/**
 * The kinds of alert HiF pushes on the events channel of the stream (flag {@code alertWs}). Each kind has its own key,
 * delivered with the other private keys of the account, which signs every alert of that kind and every request about it.
 *
 * <p>The level is fixed here, once for all: a {@link Level#strong} alert always reaches every open session; a
 * {@link Level#weak} one may be declined by a session (flag {@code alertSubscriptionWs}).
 */
public enum enumAlertType {
    /** The circle held or the display time of some accounts changed; body {@code modelCircleChange}, sent to everyone. */
    circleChange(Level.weak),
    /** The rights of the account itself changed; no body, sent to that account only, which reads its rights again. */
    rightsChange(Level.strong),
    /**
     * An event the account answered « yes » or « maybe » to starts soon, as it asked (1 hour or 1 day before); body
     * {@code modelEventReminder}, sent to that account only (HiF APRES-TESTS.md §1, approved 2026-11-13).
     */
    eventReminder(Level.weak),
    /**
     * A place freed in an event: the account, which waited for one, now has it; body {@code modelEventReminder} (the
     * event, its group, title and start), sent to that account only (HiF APRES-TESTS.md §1, approved 2026-11-14).
     */
    eventPlace(Level.weak),
    /**
     * A member of a group shares their position, moves, or stops sharing; body {@code modelSharedPosition}, sent to the
     * other members of the group connected (HiF APRES-TESTS.md §1; proposed 2026-11-14, owner without preference).
     */
    position(Level.weak);

    /** Whether a session may decline the alerts of a kind. */
    public enum Level {
        /** May be declined: missing one only leaves something shown a little late. */
        weak,
        /** Always delivered. */
        strong
    }

    private final Level level;

    enumAlertType(Level level) {
        this.level = level;
    }

    public Level level() {
        return level;
    }

    /** The name of the key of this kind among the private keys of an account. */
    public String keyName() {
        return "alert." + name();
    }
}
