package com.projectt48.T6.model.mesh;

import java.io.Serializable;
import java.util.List;

/**
 * The charter of a serverless group ({@code hif.mesh}, HiF SANS-SERVEUR.md §3.3), signed by the device key of its
 * creator and kept by the phones of the members; HiF checks it at each putting in contact and keeps nothing. Each
 * change makes a higher revision; the phones keep the highest. The name of the group is not in it: it travels between
 * members only.
 *
 * @param group the identifier of the receipt
 * @param creator the creating account
 * @param rev the revision, from 1, one by one
 * @param members the member accounts, the creator included
 * @param history {@value #CATCH_UP} (members catch up from one another) or {@value #DIRECT}
 * @param receipt the receipt of the creation, a compact JWS
 * @param device the certificate of the creator's device key, a compact JWS
 * @param iat the date of the revision
 * @param level the creator's optional rule (owner, 2026-11-15): when true, the law level of each member must be at
 *              least the creator's; chosen at the creation, it does not change afterwards
 */
public record modelMeshCharter(String group, String creator, long rev, List<String> members, String history,
                               String receipt, String device, long iat, boolean level) implements Serializable {

    /** A charter without the law-level rule. */
    public modelMeshCharter(String group, String creator, long rev, List<String> members, String history,
                            String receipt, String device, long iat) {
        this(group, creator, rev, members, history, receipt, device, iat, false);
    }

    public static final String CATCH_UP = "catchUp";
    public static final String DIRECT = "direct";
}
