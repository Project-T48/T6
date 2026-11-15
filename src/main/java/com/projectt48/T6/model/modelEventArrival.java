package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumEventPrivate;

import java.io.Serializable;

/**
 * What HiF hands to an accepted registrant who arrived on the spot of an event (HiF CARTE.md §4.4): the private content
 * of the organiser, never sent before. T8 shows it as a QR and a button to open it.
 *
 * @param idEvent the event
 * @param kind    what it is ({@code none}: the arrival is only noted)
 * @param value   the text, the address, or the identifier of the survey; empty for {@code none}
 */
public record modelEventArrival(String idEvent, enumEventPrivate kind, String value) implements Serializable {
}
