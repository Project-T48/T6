package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumTypeGroup;

import java.io.Serial;
import java.io.Serializable;

/**
 * A group placed on the map, as « autour de moi » finds it (route {@code selectGroupsAround}, HiF APRES-TESTS.md §1):
 * public or protected, never private, with its place and its distance from the centre of the search.
 */
public class modelGroupAround implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String idGroup = "";
    /** Its creator. */
    private String idUser = "";
    private enumTypeGroup typeGroup = enumTypeGroup.Public;
    private String name = "";
    private String descriptif = "";
    private String background = "";
    private long date;
    /** A group of the thirteenth circle: reported, or created by a banished account (HiF APRES-TESTS.md §11). */
    private boolean reported;
    private double latitude;
    private double longitude;
    /** From the centre of the search, in kilometres, two decimals. */
    private double distance;

    public modelGroupAround() {
    }

    public String getIdGroup() {
        return idGroup;
    }

    public void setIdGroup(String idGroup) {
        this.idGroup = idGroup;
    }

    public String getIdUser() {
        return idUser;
    }

    public void setIdUser(String idUser) {
        this.idUser = idUser;
    }

    public enumTypeGroup getTypeGroup() {
        return typeGroup == null ? enumTypeGroup.Public : typeGroup;
    }

    public void setTypeGroup(enumTypeGroup typeGroup) {
        this.typeGroup = typeGroup;
    }

    public String getName() {
        return name == null ? "" : name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescriptif() {
        return descriptif == null ? "" : descriptif;
    }

    public void setDescriptif(String descriptif) {
        this.descriptif = descriptif;
    }

    public String getBackground() {
        return background == null ? "" : background;
    }

    public void setBackground(String background) {
        this.background = background;
    }

    public long getDate() {
        return date;
    }

    public void setDate(long date) {
        this.date = date;
    }

    public boolean isReported() {
        return reported;
    }

    public void setReported(boolean reported) {
        this.reported = reported;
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

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }
}
