package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * A unique reward listed in the account copy (IDENTITY.md §5.3). Each server chooses, by its own setting, whether
 * it takes rewards back after a migration.
 *
 * @param request the request the reward answered
 * @param value its value
 */
public record modelIdentityReward(
        String request,
        String value) implements Serializable {
}
