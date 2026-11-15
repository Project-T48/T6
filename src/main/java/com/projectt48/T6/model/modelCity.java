package com.projectt48.T6.model;

import java.io.Serial;
import java.io.Serializable;

/**
 * A city of the localisation (HiF CARTE.md §3): the city an account shares (the city of its last connection to its
 * master server, routes {@code selectMyCity}, {@code updateMyCity}, {@code selectUserCity}), the city where a group was
 * created ({@code selectGroupCity}, the search), or a city of the list the search offers ({@code selectGroupCities}).
 * Never an address nor a precise place: the centre of the city according to DB-IP.
 */
public class modelCity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** The account shares its city, or the group has one. */
    private boolean shared;
    /** Empty while the city is unknown (a private address, no DB-IP file yet): shared, but nothing to show. */
    private String city = "";
    private String country = "";
    private double latitude;
    private double longitude;
    /** When the city was read (an account), in milliseconds. */
    private long seenAt;
    /** HiF serves the zone of the city: the mini-map can be drawn. Outside, only the name is shown. */
    private boolean known;
    /** In the list of the search: how many groups the reader can find there. */
    private int groups;

    public modelCity() {
    }

    /** Is there a city to show? */
    public boolean isLocated() {
        return city != null && !city.isEmpty();
    }

    public boolean isShared() {
        return shared;
    }

    public void setShared(boolean shared) {
        this.shared = shared;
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

    public long getSeenAt() {
        return seenAt;
    }

    public void setSeenAt(long seenAt) {
        this.seenAt = seenAt;
    }

    public boolean isKnown() {
        return known;
    }

    public void setKnown(boolean known) {
        this.known = known;
    }

    public int getGroups() {
        return groups;
    }

    public void setGroups(int groups) {
        this.groups = groups;
    }
}
