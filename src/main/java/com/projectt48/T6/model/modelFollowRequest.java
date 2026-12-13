package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumRequestState;

import java.io.Serializable;

/**
 * One account following another (HiF SUIVIS-ESPACES.md, owner 2026-12-12): body of the alert {@code followRequest},
 * and one row of the lists HiF gives each account (whom it follows, who follows it, the requests). Following goes one
 * way only: {@code idFollower} reads the news of {@code idFollowed}.
 *
 * @param idFollower the account that follows, or would follow
 * @param idFollowed the account followed
 * @param askedBy    who made the request: {@code idFollower} asked to follow, or {@code idFollowed} invited them to
 * @param state      where it stands; {@code null} for a state this version does not know
 * @param askedAt    when it was asked, in milliseconds since the epoch
 * @param answeredAt when it was answered, 0 while it waits
 * @param retryAt    after a refusal, from when {@code askedBy} may ask again; 0 otherwise
 */
public record modelFollowRequest(String idFollower, String idFollowed, String askedBy, enumRequestState state,
                                 long askedAt, long answeredAt, long retryAt) implements Serializable {

    /** The account that must answer: the other one than {@code askedBy}. */
    public String answeredBy() {
        if (askedBy == null) return null;
        return askedBy.equals(idFollower) ? idFollowed : idFollower;
    }

    /** Is the follow accepted? */
    public boolean active() {
        return state == enumRequestState.accepted;
    }
}
