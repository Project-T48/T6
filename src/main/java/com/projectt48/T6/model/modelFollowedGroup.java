package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumTypeGroup;

import java.io.Serializable;

/**
 * An account one follows created a group (HiF SUIVIS-ESPACES.md S4, owner 2026-12-12: private ones included): body of
 * the alert {@code followedGroup}. A private group shows its name only, as the search does: enough to ask to enter.
 *
 * @param idGroup   the new group
 * @param name      its name
 * @param typeGroup its type; {@code null} for a type this version does not know
 * @param idCreator the account followed, who created it
 * @param createdAt when, in milliseconds since the epoch
 */
public record modelFollowedGroup(String idGroup, String name, enumTypeGroup typeGroup, String idCreator,
                                 long createdAt) implements Serializable {
}
