package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * What every instance shows of the account, given by its master inside the public card (owner of HiF, 2026-12-08: « la
 * plus propre et la plus facilement maintenable », the public identity can grow without changing how it travels).
 * The person carries the card to each secondary at every entry; the secondary keeps it under the global id and shows
 * it to the other members as it shows its own accounts. It is changed on the master only.
 *
 * <p>New fields go at the end: a secondary of the same major version that does not know them leaves them out.
 *
 * @param name      the name shown, never blank
 * @param signature the signature, empty for none
 * @param photo     the SHA-256 of the profile photo's bytes, base64url without padding; empty without a photo. The
 *                  photo itself is given by the client once to each secondary, which keeps it only if its bytes have
 *                  this digest
 */
public record modelPublicIdentity(
        String name,
        String signature,
        String photo) implements Serializable {
}
