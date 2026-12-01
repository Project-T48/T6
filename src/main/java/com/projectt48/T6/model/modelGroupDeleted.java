package com.projectt48.T6.model;

import java.io.Serializable;

/**
 * Body of the alert {@code groupDeleted}: the creator deleted a group the account was a member of (owner, 2026-12-01).
 *
 * @param idGroup   the group, gone
 * @param name      its name as it was, so that the alert still says which one
 * @param idCreator its creator, who deleted it
 * @param deletedAt when, in milliseconds since the epoch
 */
public record modelGroupDeleted(String idGroup, String name, String idCreator, long deletedAt) implements Serializable {
}
