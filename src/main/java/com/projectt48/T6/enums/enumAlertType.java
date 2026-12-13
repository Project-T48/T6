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
     * An event the account is an accepted registrant of starts in an hour; body {@code modelEventReminder}, sent to
     * that account only (HiF APRES-TESTS.md §1, approved 2026-11-13; CARTE.md §4).
     */
    eventReminder(Level.weak),
    /**
     * A member asks to register to an event; body {@code modelEventRequest}, sent to its organiser only (HiF CARTE.md
     * §4.3: « l'user dit oui ou non via une petite notif », owner, 2026-11-15).
     */
    eventRequest(Level.weak),
    /**
     * The organiser accepted or refused a registration, or took an accepted registrant back; body
     * {@code modelEventRequest}, sent to that member only (HiF CARTE.md §4.3).
     */
    eventDecision(Level.weak),
    /**
     * The administration announced, moved or called off a maintenance of HiF; body {@code modelMaintenance}, sent to
     * everyone connected, and again to each account that connects while it is announced (HiF APRES-TESTS.md §13,
     * owner, 2026-11-16: a notice the administration sets, 0 meaning at once, then no T8 connected). A start of 0
     * means called off.
     */
    maintenance(Level.strong),
    /**
     * The creator deleted a group the account was a member of; body {@code modelGroupDeleted}, sent to each member
     * but the creator (owner, 2026-12-01: the deletion goes to the Alerts section too, not only to a short message of
     * the bubble). Weak: missing it only leaves the group to vanish at the next reload, as before.
     */
    groupDeleted(Level.weak),
    /**
     * A conversation between two accounts (HiF CONVERSATIONS.md, owner 2026-12-08): someone asks to talk with the
     * account (state {@code pending}, sent to the one asked), or the one asked accepted (state {@code accepted}, sent
     * to the one who asked); body {@code modelConversationRequest}. Strong: the request waits for an answer, and it is
     * kept for the accounts that are not connected. A refusal is not announced.
     */
    conversationRequest(Level.strong),
    /**
     * Following an account (HiF SUIVIS-ESPACES.md, owner 2026-12-12): someone asks to follow the account, or invites it
     * to follow them (state {@code pending}, sent to the one who must answer), or the request was accepted (state
     * {@code accepted}, sent to the one who asked); body {@code modelFollowRequest}. Strong: the request waits for an
     * answer. A refusal is not announced.
     */
    followRequest(Level.strong),
    /**
     * The creator of a group invites the account into it (state {@code pending}, sent to the one invited), or the one
     * invited accepted (state {@code accepted}, sent to the creator); body {@code modelGroupInvitation} (HiF
     * SUIVIS-ESPACES.md). Strong: the invitation waits for an answer. A refusal is not announced.
     */
    groupInvitation(Level.strong),
    /**
     * An account the account follows created a group, private ones included (HiF SUIVIS-ESPACES.md S4); body
     * {@code modelFollowedGroup}, sent to each accepted follower. Weak: a session may decline it.
     */
    followedGroup(Level.weak);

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
