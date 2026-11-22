package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * Emergency migration ({@code hif.emergency}, IDENTITY.md §4 and §5.7): signed by the new master, which names itself,
 * and carrying its proof — the basis card and the consent of one of its devices — so that any server verifies it alone.
 *
 * @param id global identifier
 * @param v new version
 * @param prev digest of the previous link
 * @param origin address of the new master
 * @param key its public key, base64url
 * @param iat date
 * @param basis digest of the most recent public card the new master relies on
 * @param card that card, compact JWS: signed by the previous master, it lists the devices
 * @param consent the consent of one of those devices, compact JWS ({@code hif.consent})
 */
public record modelIdentityEmergency(
        String id,
        long v,
        String prev,
        String origin,
        String key,
        long iat,
        String basis,
        String card,
        String consent) implements Serializable {
}
