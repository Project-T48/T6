package com.projectt48.T6.model.mesh;

import java.io.Serializable;

/**
 * The key of a device ({@code hif.device}, HiF SANS-SERVEUR.md §3.1), certified by the HiF of its account. V2 gives the
 * user no signing key of their own: this one lets a device sign the charter of a serverless group and its messages.
 * The private key never leaves the device.
 *
 * @param sub the account (idUser) on that HiF
 * @param dev the installation ({@code nameT8})
 * @param key the public Ed25519 key of the device, base64url
 * @param iat date
 * @param exp the end of validity
 */
public record modelIdentityDevice(String sub, String dev, String key, long iat, long exp) implements Serializable {
}
