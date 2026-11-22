package com.projectt48.T6.enums;

import com.projectt48.T6.model.identity.modelIdentityBirth;
import com.projectt48.T6.model.identity.modelIdentityCard;
import com.projectt48.T6.model.identity.modelIdentityConsent;
import com.projectt48.T6.model.identity.modelIdentityCopy;
import com.projectt48.T6.model.identity.modelIdentityCountersign;
import com.projectt48.T6.model.identity.modelIdentityDelete;
import com.projectt48.T6.model.identity.modelIdentityEmergency;
import com.projectt48.T6.model.identity.modelIdentityExport;
import com.projectt48.T6.model.identity.modelIdentityMove;
import com.projectt48.T6.model.identity.modelIdentityReceipt;
import com.projectt48.T6.model.identity.modelIdentityReturn;
import com.projectt48.T6.model.identity.modelIdentityRevocation;
import com.projectt48.T6.model.identity.modelIdentityRevoke;
import com.projectt48.T6.model.identity.modelIdentityRotation;
import com.projectt48.T6.model.identity.modelIdentityTicket;
import com.projectt48.T6.model.identity.modelIdentityToken;
import com.projectt48.T6.model.mesh.modelIdentityDevice;
import com.projectt48.T6.model.mesh.modelMeshCharter;
import com.projectt48.T6.model.mesh.modelMeshMessage;
import com.projectt48.T6.model.mesh.modelMeshReceipt;

import java.util.HashMap;
import java.util.Map;

/**
 * The signed documents of the identity (IDENTITY.md): the {@code typ} written in the header of each one, and the
 * record its content is read into. The {@code typ} values belong to the document format: they never change.
 */
public enum enumIdentityDocument {
    birth("hif.birth", modelIdentityBirth.class),
    rotation("hif.server.rotation", modelIdentityRotation.class),
    revocation("hif.server.revocation", modelIdentityRevocation.class),
    move("hif.move", modelIdentityMove.class),
    emergency("hif.emergency", modelIdentityEmergency.class),
    returnTo("hif.return", modelIdentityReturn.class),
    countersign("hif.countersign", modelIdentityCountersign.class),
    card("hif.card", modelIdentityCard.class),
    ticket("hif.ticket", modelIdentityTicket.class),
    token("hif.migration.token", modelIdentityToken.class),
    receipt("hif.migration.receipt", modelIdentityReceipt.class),
    copy("hif.copy", modelIdentityCopy.class),
    export("hif.migration.export", modelIdentityExport.class),
    revoke("hif.revoke", modelIdentityRevoke.class),
    delete("hif.delete", modelIdentityDelete.class),
    /** The consent of a device to an emergency migration, carried by the emergency link (IDENTITY.md §5.7). */
    consent("hif.consent", modelIdentityConsent.class),
    /** The key of a device, certified by its HiF (SANS-SERVEUR.md §3.1). */
    device("hif.device", modelIdentityDevice.class),
    /** The receipt of the creation of a serverless group, signed by HiF (§3.2). */
    meshReceipt("hif.mesh.receipt", modelMeshReceipt.class),
    /** The charter of a serverless group, signed by the device key of its creator (§3.3). */
    meshCharter("hif.mesh", modelMeshCharter.class),
    /** A message of a serverless group, signed by the device key of its author (§3.4). */
    meshMessage("hif.mesh.message", modelMeshMessage.class);

    private static final Map<String, enumIdentityDocument> BY_TYP = new HashMap<>();

    static {
        for (enumIdentityDocument document : values()) BY_TYP.put(document.typ, document);
    }

    private final String typ;
    private final Class<? extends Record> model;

    enumIdentityDocument(String typ, Class<? extends Record> model) {
        this.typ = typ;
        this.model = model;
    }

    /** @return the {@code typ} of the header */
    public String typ() {
        return typ;
    }

    /** @return the record the content is read into */
    public Class<? extends Record> model() {
        return model;
    }

    /** @return the document of this {@code typ}, or {@code null} */
    public static enumIdentityDocument ofTyp(String typ) {
        return BY_TYP.get(typ);
    }
}
