package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumEventPrivate;
import com.projectt48.T6.enums.enumEventRegistration;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * An event of a group (HiF CARTE.md §4): a rendezvous place on the map, dates, registrations asked by the members and
 * accepted or refused by the organiser, and optionally a private content handed on the spot. Read by whoever may read
 * the group (its type decides); readable 30 days after its end, marked past, then erased.
 *
 * <p>The place is hidden by default (owner, 2026-11-15): only the organiser and the accepted registrants receive it,
 * unless the organiser chose to show it ({@link #isPlaceVisible()}). The others see the event, the zone it is in and
 * the number of registrants.
 */
public class modelGroupEvent implements Serializable {

    @Serial
    private static final long serialVersionUID = 2L;

    private String idEvent = "";
    private String idGroup = "";
    private String idAuthor = "";
    private String title = "";
    private String description = "";
    private long startsAt;
    private long endsAt;
    private long createdAt;
    /** The name of the zone HiF serves around the place (« France », « Auvergne-Rhône-Alpes »), for everyone. */
    private String zone = "";
    /** The organiser shows the place to everyone who sees the event. */
    private boolean placeVisible;
    /** This reader receives the place: {@link #latitude} and {@link #longitude} are then filled. */
    private boolean placeShown;
    private double latitude;
    private double longitude;
    /** What the accepted registrants receive on the spot; its value never travels with the event. */
    private enumEventPrivate privateKind = enumEventPrivate.none;
    /** How many registrants the organiser accepted. */
    private int registered;
    /** This reader's registration. */
    private enumEventRegistration myState = enumEventRegistration.none;
    /** This reader arrived on the spot (an accepted registrant). */
    private boolean myArrived;
    /** For the organiser only: the accounts that asked and wait for an answer, the accepted ones, those who arrived. */
    private ArrayList<String> requested = new ArrayList<>();
    private ArrayList<String> accepted = new ArrayList<>();
    private ArrayList<String> arrived = new ArrayList<>();

    public modelGroupEvent() {
    }

    /** Is the event over? */
    public boolean isPast(long now) {
        return endsAt <= now;
    }

    public String getIdEvent() {
        return idEvent;
    }

    public void setIdEvent(String idEvent) {
        this.idEvent = idEvent;
    }

    public String getIdGroup() {
        return idGroup;
    }

    public void setIdGroup(String idGroup) {
        this.idGroup = idGroup;
    }

    public String getIdAuthor() {
        return idAuthor;
    }

    public void setIdAuthor(String idAuthor) {
        this.idAuthor = idAuthor;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description == null ? "" : description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(long startsAt) {
        this.startsAt = startsAt;
    }

    public long getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(long endsAt) {
        this.endsAt = endsAt;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public String getZone() {
        return zone == null ? "" : zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }

    public boolean isPlaceVisible() {
        return placeVisible;
    }

    public void setPlaceVisible(boolean placeVisible) {
        this.placeVisible = placeVisible;
    }

    public boolean isPlaceShown() {
        return placeShown;
    }

    public void setPlaceShown(boolean placeShown) {
        this.placeShown = placeShown;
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

    public enumEventPrivate getPrivateKind() {
        return privateKind == null ? enumEventPrivate.none : privateKind;
    }

    public void setPrivateKind(enumEventPrivate privateKind) {
        this.privateKind = privateKind;
    }

    public int getRegistered() {
        return registered;
    }

    public void setRegistered(int registered) {
        this.registered = registered;
    }

    public enumEventRegistration getMyState() {
        return myState == null ? enumEventRegistration.none : myState;
    }

    public void setMyState(enumEventRegistration myState) {
        this.myState = myState;
    }

    public boolean isMyArrived() {
        return myArrived;
    }

    public void setMyArrived(boolean myArrived) {
        this.myArrived = myArrived;
    }

    public List<String> getRequested() {
        return requested == null ? List.of() : requested;
    }

    public void setRequested(List<String> requested) {
        this.requested = new ArrayList<>(requested);
    }

    public List<String> getAccepted() {
        return accepted == null ? List.of() : accepted;
    }

    public void setAccepted(List<String> accepted) {
        this.accepted = new ArrayList<>(accepted);
    }

    public List<String> getArrived() {
        return arrived == null ? List.of() : arrived;
    }

    public void setArrived(List<String> arrived) {
        this.arrived = new ArrayList<>(arrived);
    }
}
