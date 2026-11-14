package com.projectt48.T6.model;

import java.io.Serial;
import java.io.Serializable;

/**
 * What HiF says of its map (route {@code selectMapZone}, HiF APRES-TESTS.md §1): the caller's city found from its IP
 * when it found one (never the address), the zone the operator chose, whether the tiles are there, and the attributions
 * the map must show.
 */
public class modelMapZone implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** The IP gave a city (not for a private address, nor before HiF has its DB-IP file). */
    private boolean located;
    private double latitude;
    private double longitude;
    private String city = "";
    private String country = "";
    /** The zone of the map, in degrees. */
    private double west;
    private double south;
    private double east;
    private double north;
    private String zoneName = "";
    private int maxZoom;
    /** HiF serves the tiles of its zone (an extract is there). */
    private boolean tiles;
    /** « © contributeurs OpenStreetMap », Protomaps, DB-IP: to show on the map. */
    private String attribution = "";

    public modelMapZone() {
    }

    public boolean isLocated() {
        return located;
    }

    public void setLocated(boolean located) {
        this.located = located;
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

    public double getWest() {
        return west;
    }

    public void setWest(double west) {
        this.west = west;
    }

    public double getSouth() {
        return south;
    }

    public void setSouth(double south) {
        this.south = south;
    }

    public double getEast() {
        return east;
    }

    public void setEast(double east) {
        this.east = east;
    }

    public double getNorth() {
        return north;
    }

    public void setNorth(double north) {
        this.north = north;
    }

    public String getZoneName() {
        return zoneName == null ? "" : zoneName;
    }

    public void setZoneName(String zoneName) {
        this.zoneName = zoneName;
    }

    public int getMaxZoom() {
        return maxZoom;
    }

    public void setMaxZoom(int maxZoom) {
        this.maxZoom = maxZoom;
    }

    public boolean isTiles() {
        return tiles;
    }

    public void setTiles(boolean tiles) {
        this.tiles = tiles;
    }

    public String getAttribution() {
        return attribution == null ? "" : attribution;
    }

    public void setAttribution(String attribution) {
        this.attribution = attribution;
    }
}
