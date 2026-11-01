/*
 *
 */
package com.projectt48.T6.enums;

/**
 * What HiF answers (in {@code Code_Return.reussite}) to {@code deleteMessage} and {@code deleteGroup}.
 *
 * <p>The two values are the only ones a client has to handle once the call itself succeeded:
 * <ul>
 *     <li>{@link #ok}: the database rows are gone and the stored files were (or are being) purged;</li>
 *     <li>{@link #notFound}: nothing was deleted. The server does not say whether the item does not
 *     exist or belongs to someone else, so the existence of other people's messages and groups is not
 *     revealed. A client that asked twice reads it as "already gone".</li>
 * </ul>
 * A failed call (missing parameter, database down) is not a value of this enum: it is an unsuccessful
 * state with a reason, as for every other route.
 */
public enum enumRefReturnDelete {
    ok,
    notFound
}
