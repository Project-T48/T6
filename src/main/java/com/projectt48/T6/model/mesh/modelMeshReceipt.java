package com.projectt48.T6.model.mesh;

import java.io.Serializable;

/**
 * The receipt of the creation of a serverless group ({@code hif.mesh.receipt}, HiF SANS-SERVEUR.md §3.2), signed by the
 * HiF that took the price. One group at a time: only the receipt of the creator's last purchase of this kind is valid.
 *
 * @param group the identifier of the group, drawn by HiF
 * @param creator the creating account
 * @param iat the time of the purchase
 */
public record modelMeshReceipt(String group, String creator, long iat) implements Serializable {
}
