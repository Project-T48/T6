package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * The birth record of an identity ({@code hif.birth}, IDENTITY.md §3.1), signed once by its first master.
 * Its digest is the global identifier. It carries no data of the user.
 *
 * @param v always 0
 * @param origin address of the first master
 * @param key its Ed25519 public key, base64url
 * @param iat birth date, epoch milliseconds
 * @param nonce 16 random bytes, base64url
 */
public record modelIdentityBirth(
        long v,
        String origin,
        String key,
        long iat,
        String nonce) implements Serializable {
}
