package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumConversationState;

import java.io.Serializable;

/**
 * A request to talk between two accounts (HiF CONVERSATIONS.md, owner 2026-12-08): body of the alert
 * {@code conversationRequest}, and one row of the list of requests HiF gives each account (those it received and
 * those it sent).
 *
 * @param idGroup    the conversation, a {@code Private} group locked to the two accounts
 * @param idFrom     the account that asked
 * @param idTo       the account asked
 * @param state      where the request stands; {@code null} for a state this version does not know
 * @param askedAt    when it was asked, in milliseconds since the epoch
 * @param answeredAt when it was answered, 0 while it waits
 * @param retryAt    after a refusal, from when {@code idFrom} may ask again; 0 otherwise
 */
public record modelConversationRequest(String idGroup, String idFrom, String idTo, enumConversationState state,
                                       long askedAt, long answeredAt, long retryAt) implements Serializable {
}
