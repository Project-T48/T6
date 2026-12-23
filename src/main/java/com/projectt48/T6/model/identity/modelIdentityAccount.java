package com.projectt48.T6.model.identity;

import java.io.Serializable;
import java.util.List;

/**
 * The account as the master copies it (IDENTITY.md §5.3): what the user could type again, never a password hash, a
 * second-factor secret, a rescue key, a passkey or a token. No circle: HiF computes it from the points on each server
 * (POINTS-V2.md §1).
 *
 * @param email the address, which identifies the T10 account to create again on a new master
 * @param name first and last name
 * @param signature the profile signature
 * @param birthDate date of birth
 * @param registeredAt the original registration date
 * @param read13Circle the choice to read the 13th circle
 * @param language the T10 language, a BCP 47 tag
 * @param darkTheme the T10 theme
 * @param photo base64url SHA-256 of the profile photo, empty without one
 * @param purchases the items bought, each tied to the circle it was bought in
 * @param rewards the unique rewards
 * @param fall the tier the account is in, or whose count still runs (owner, 2026-12-23), as in the card; {@code null}
 *             without one, and in a copy from a HiF that did not say it
 */
public record modelIdentityAccount(
        String email,
        String name,
        String signature,
        long birthDate,
        long registeredAt,
        boolean read13Circle,
        String language,
        boolean darkTheme,
        String photo,
        List<modelIdentityPurchase> purchases,
        List<modelIdentityReward> rewards,
        modelIdentityFall fall) implements Serializable {
}
