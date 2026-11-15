package com.projectt48.T6.enums;

/**
 * What an event hands to its accepted registrants when they arrive on the spot (HiF CARTE.md §4.4, owner's answer 4):
 * a private content of the organiser, chosen at the creation. T8 shows it as a QR and a button to open it.
 */
public enum enumEventPrivate {
    /** Nothing: the arrival is only noted. */
    none,
    /** A text of the organiser. */
    text,
    /** A web address (https). */
    url,
    /** A survey of the group, by its identifier. */
    survey;

    /** The kind of this name, or {@code null}. */
    public static enumEventPrivate of(String name) {
        if (name == null) return null;
        for (enumEventPrivate kind : values()) if (kind.name().equals(name.strip())) return kind;
        return null;
    }
}
