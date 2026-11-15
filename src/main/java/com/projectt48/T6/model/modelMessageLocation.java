package com.projectt48.T6.model;

import java.io.Serial;
import java.io.Serializable;

/**
 * A location sent in a group (HiF CARTE.md §4.1), a media {@code complexMap} of a message: always the zone HiF read
 * itself from the sender's IP when it was sent (the phone cannot forge it), and, when the sender chose it, the precise
 * position of the phone. Read by whoever may read the messages of the group.
 */
public class modelMessageLocation implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String idMessage = "";
    /** The sender. */
    private String idUser = "";
    /** The city HiF read from the sender's IP, its country and its centre; empty when the IP said nothing. */
    private String city = "";
    private String country = "";
    private double latitude;
    private double longitude;
    /** The sender added the precise position of the phone. */
    private boolean fine;
    private double fineLatitude;
    private double fineLongitude;
    /** HiF serves the zone of the place shown: the mini-map can be drawn. Outside, only the words are shown. */
    private boolean known;
    /** When it was sent, in milliseconds. */
    private long sentAt;

    public modelMessageLocation() {
    }

    /** Is there a city read from the IP? */
    public boolean isLocated() {
        return city != null && !city.isEmpty();
    }

    /** The latitude to centre a map on: the precise position when there is one, the centre of the city otherwise. */
    public double centreLatitude() {
        return fine ? fineLatitude : latitude;
    }

    /** The longitude to centre a map on. */
    public double centreLongitude() {
        return fine ? fineLongitude : longitude;
    }

    public String getIdMessage() {
        return idMessage == null ? "" : idMessage;
    }

    public void setIdMessage(String idMessage) {
        this.idMessage = idMessage;
    }

    public String getIdUser() {
        return idUser == null ? "" : idUser;
    }

    public void setIdUser(String idUser) {
        this.idUser = idUser;
    }

    public String getCity() {
        return city == null ? "" : city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country == null ? "" : country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public boolean isFine() {
        return fine;
    }

    public void setFine(boolean fine) {
        this.fine = fine;
    }

    public double getFineLatitude() {
        return fineLatitude;
    }

    public void setFineLatitude(double fineLatitude) {
        this.fineLatitude = fineLatitude;
    }

    public double getFineLongitude() {
        return fineLongitude;
    }

    public void setFineLongitude(double fineLongitude) {
        this.fineLongitude = fineLongitude;
    }

    public boolean isKnown() {
        return known;
    }

    public void setKnown(boolean known) {
        this.known = known;
    }

    public long getSentAt() {
        return sentAt;
    }

    public void setSentAt(long sentAt) {
        this.sentAt = sentAt;
    }
}
