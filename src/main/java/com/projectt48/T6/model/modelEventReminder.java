package com.projectt48.T6.model;

import java.io.Serializable;

/**
 * Body of the alerts {@code eventReminder} (an event the account answered starts soon) and {@code eventPlace} (the
 * account, on the waiting list, now has a place) (HiF APRES-TESTS.md §1).
 *
 * @param idEvent  the event
 * @param idGroup  its group
 * @param title    its title, as its author wrote it
 * @param startsAt when it starts, in milliseconds since the epoch
 */
public record modelEventReminder(String idEvent, String idGroup, String title, long startsAt) implements Serializable {
}
