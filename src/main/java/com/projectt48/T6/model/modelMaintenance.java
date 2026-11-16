package com.projectt48.T6.model;

import java.io.Serializable;

/**
 * Body of the alert {@code maintenance}: a maintenance of HiF the administration announced (HiF APRES-TESTS.md §13).
 * From its start, HiF closes the stream of every T8 and refuses their calls until the administration reopens; the end,
 * when given, is only what the users are told.
 *
 * @param startsAt when the doors close, in milliseconds since the epoch; 0 when the maintenance was called off
 * @param endsAt   when the administration expects to reopen, in milliseconds since the epoch; 0 when it did not say
 */
public record modelMaintenance(long startsAt, long endsAt) implements Serializable {

    /** Was the maintenance called off (or reopened before anyone was told)? */
    public boolean calledOff() {
        return startsAt <= 0;
    }
}
