package com.projectt48.T6.enums;

/**
 * Where a request to talk between two accounts stands (HiF CONVERSATIONS.md, owner 2026-12-08). A name this version
 * does not know arrives as {@code null}: the request is then ignored.
 */
public enum enumConversationState {
    /** Asked, waiting for the answer of the one asked: nothing else reaches them before it. */
    pending,
    /** Accepted: both accounts are members of the conversation. */
    accepted,
    /** Refused: the one who asked may ask again once {@code retryAt} has passed. */
    refused
}
