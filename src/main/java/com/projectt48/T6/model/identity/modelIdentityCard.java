package com.projectt48.T6.model.identity;

import java.io.Serializable;
import java.util.List;

/**
 * The public card ({@code hif.card}, IDENTITY.md §5.1), signed by the current master at each connection.
 * A secondary keeps it in memory only.
 *
 * @param id global identifier
 * @param v account version
 * @param link digest of the last link of the chain
 * @param origin address of the current master
 * @param key its public key, base64url
 * @param circle circle identifier; each server applies its own rules to it (V15)
 * @param online the user is connected to the master at this instant
 * @param iat date
 * @param possessions the items owned, bought on the master (owner, 2026-11-16): each instance applies them only if its
 *                    own circles and contents allow; never null (empty for none)
 * @param complexContent the right to create complex contents (events, surveys) was bought on the master
 * @param major the major version of the HiF that signed it (owner, 2026-11-16): an instance of another major version
 *              refuses it; 0 in a card from a HiF that did not say it
 * @param devices the public keys (base64url) of the devices registered on the master (IDENTITY.md §5.7; owner,
 *                2026-11-22): one of them consents to an emergency migration; never null (empty for none, and in a
 *                card from a HiF that did not say it)
 * @param identity the public identity every instance shows of the account (owner, 2026-12-08); {@code null} in a card
 *                 from a HiF that did not give it
 * @param fall the tier the account is in, or whose count still runs (owner, 2026-12-23): each instance applies it;
 *             {@code null} without one, and in a card from a HiF that did not say it
 */
public record modelIdentityCard(
        String id,
        long v,
        String link,
        String origin,
        String key,
        String circle,
        boolean online,
        long iat,
        List<modelIdentityPossession> possessions,
        boolean complexContent,
        int major,
        List<String> devices,
        modelPublicIdentity identity,
        modelIdentityFall fall) implements Serializable {
}
