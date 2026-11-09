package com.projectt48.T6.model;

import java.io.Serializable;
import java.util.List;

/**
 * Body of the alert {@code circleChange}: the accounts whose circle held or display time changed, as HiF computed them
 * (after a computation of the points, or a purchase). Only public values travel here; the rights in detail stay
 * private, read by the account itself.
 *
 * @param changes one entry per account that changed
 */
public record modelCircleChange(List<Entry> changes) implements Serializable {

    /**
     * @param idUser      the account
     * @param idCircle    the circle it now holds
     * @param timeDisplay how long its messages now stay displayed, in milliseconds
     */
    public record Entry(String idUser, String idCircle, long timeDisplay) implements Serializable {
    }
}
