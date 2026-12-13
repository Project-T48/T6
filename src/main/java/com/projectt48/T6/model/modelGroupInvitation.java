package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumRequestState;
import com.projectt48.T6.enums.enumTypeGroup;

import java.io.Serializable;

/**
 * The creator of a group invites an account into it (HiF SUIVIS-ESPACES.md, owner 2026-12-12): body of the alert
 * {@code groupInvitation}, and one row of the invitations HiF gives each account (received and sent).
 *
 * @param idGroup    the group, or the personal space, the account is invited into
 * @param groupName  its name as its members see it (« Espace » for a personal space)
 * @param typeGroup  its type; {@code null} for a type this version does not know
 * @param spaceOf    the owner of a personal space, {@code null} for an ordinary group
 * @param idFrom     the creator, who invites
 * @param idTo       the account invited
 * @param state      where it stands; {@code null} for a state this version does not know
 * @param askedAt    when it was sent, in milliseconds since the epoch
 * @param answeredAt when it was answered, 0 while it waits
 * @param retryAt    after a refusal, from when the creator may invite again; 0 otherwise
 */
public record modelGroupInvitation(String idGroup, String groupName, enumTypeGroup typeGroup, String spaceOf,
                                   String idFrom, String idTo, enumRequestState state, long askedAt, long answeredAt,
                                   long retryAt) implements Serializable {
}
