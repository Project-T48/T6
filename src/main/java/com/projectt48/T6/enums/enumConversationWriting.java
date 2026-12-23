package com.projectt48.T6.enums;

/**
 * In a conversation between two accounts one of which is in the 13th circle, may that one write (HiF UNDERGROUND.md §6.4,
 * owner 2026-12-23)? It always reads; the other one always writes and decides. {@code null} for every other group.
 */
public enum enumConversationWriting {
    /** It only reads: the state of every stay until the other one decides otherwise. */
    locked,
    /** The other one lets it write; it may change its mind. */
    opened
}
