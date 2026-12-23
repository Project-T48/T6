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
    refused,
    /**
     * An alert only, never the state of a request (HiF UNDERGROUND.md §6.4, owner 2026-12-23): {@code idFrom} entered the
     * 13th circle, where it only reads this conversation; {@code idTo} may let it write.
     */
    writingAsked,
    /** An alert only: {@code idFrom} lets {@code idTo}, in the 13th circle, write in the conversation. */
    writingOpened,
    /** An alert only: {@code idFrom} no longer lets {@code idTo} write in the conversation. */
    writingClosed
}
