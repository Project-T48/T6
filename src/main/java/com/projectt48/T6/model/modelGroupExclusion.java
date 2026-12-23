package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumGroupExclusion;

import java.io.Serializable;

/**
 * One line of the history of the bans (HiF BANNISSEMENTS.md, owner 2026-12-23): read by the account concerned and by the
 * creator of the group.
 *
 * @param idExclusion growing: the next page asks for what is before it
 * @param idGroup     the group, which may be deleted since
 * @param groupName   its name when it happened
 * @param idUser      the account concerned
 * @param userName    its name today, {@code ""} when its profile is gone
 * @param idActor     who acted; {@code null} when unknown or deleted since
 * @param actorName   their name today, {@code ""} when there is none
 * @param moderation  they acted as HiF's moderator, not as the creator of the group
 * @param kind        what happened; {@code null} for a kind this version does not know
 * @param reason      what the actor wrote, {@code ""} when nothing
 * @param at          when, in milliseconds since the epoch
 */
public record modelGroupExclusion(long idExclusion, String idGroup, String groupName, String idUser, String userName,
                                  String idActor, String actorName, boolean moderation, enumGroupExclusion kind,
                                  String reason, long at) implements Serializable {
}
