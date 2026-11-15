package com.projectt48.T6.enums;

/**
 * The registration of an account to an event (HiF CARTE.md §4.3): a member asks, the organiser answers yes or no. A
 * refusal is final for that event; the organiser may also take back an accepted registrant.
 */
public enum enumEventRegistration {
    /** Not registered, never asked (or withdrew). */
    none,
    /** Asked, waiting for the organiser. */
    requested,
    /** Accepted by the organiser: sees the place, receives the private content on the spot. */
    accepted,
    /** Refused by the organiser, for good. */
    refused;

    /** The state of this name, or {@code null}. */
    public static enumEventRegistration of(String name) {
        if (name == null) return null;
        for (enumEventRegistration state : values()) if (state.name().equals(name.strip())) return state;
        return null;
    }
}
