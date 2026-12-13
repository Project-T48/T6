package com.projectt48.T6.enums;

/**
 * Where a request between two accounts stands: following an account, or an invitation into a group (HiF
 * SUIVIS-ESPACES.md, owner 2026-12-12). A name this version does not know arrives as {@code null}: the request is then
 * ignored.
 */
public enum enumRequestState {
    /** Asked, waiting for the answer of the other account. */
    pending,
    /** Accepted. */
    accepted,
    /** Refused: the one who asked may ask again once {@code retryAt} has passed. */
    refused
}
