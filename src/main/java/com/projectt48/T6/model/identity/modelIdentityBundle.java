package com.projectt48.T6.model.identity;

import java.io.Serializable;
import java.util.List;

/**
 * What the user carries to a server in one go (IDENTITY.md §1.4): signed documents in compact form, the chain first,
 * in its order, then the server key documents, the public card, the ticket or the order.
 *
 * @param documents the compact documents
 */
public record modelIdentityBundle(List<String> documents) implements Serializable {
}
