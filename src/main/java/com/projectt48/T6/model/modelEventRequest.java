package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumEventRegistration;

import java.io.Serializable;

/**
 * Body of the alerts {@code eventRequest} (a member asks to register: sent to the organiser) and {@code eventDecision}
 * (the organiser answered: sent to the member) (HiF CARTE.md §4.3, the « petite notification » of the owner).
 *
 * @param idEvent  the event
 * @param idGroup  its group
 * @param title    its title
 * @param startsAt when it starts, in milliseconds since the epoch
 * @param idUser   the member who asked
 * @param state    {@code requested} for a request; {@code accepted} or {@code refused} for a decision (a registrant
 *                 the organiser took back is {@code refused})
 */
public record modelEventRequest(String idEvent, String idGroup, String title, long startsAt, String idUser,
                                enumEventRegistration state) implements Serializable {
}
