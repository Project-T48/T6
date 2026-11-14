package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumEventAnswer;
import com.projectt48.T6.enums.enumEventReminder;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * An event of a group (HiF APRES-TESTS.md §1): dated, with a place, created by a member who bought the right to create
 * complex contents. Read by the members whose law level is at least its author's; readable 30 days after its end,
 * marked past, then erased.
 */
public class modelGroupEvent implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String idEvent = "";
    private String idGroup = "";
    private String idAuthor = "";
    private String title = "";
    private String description = "";
    private double latitude;
    private double longitude;
    /** Milliseconds since the epoch. */
    private long startsAt;
    private long endsAt;
    private long createdAt;
    /** The places the author set; 0 for no limit. Once they are taken, a « yes » goes to the waiting list. */
    private int places;
    /** Presence is proven on the spot (a code that changes every 10 seconds and the precise position). */
    private boolean presenceProof;
    /** The secret the author's phone computes the code from (base 32); given to the author only, empty otherwise. */
    private String presenceSecret = "";
    /** The step of the code lasts this long, in milliseconds (10 000). */
    private long presenceStepMs;
    /** The server's clock when it answered: the author's phone corrects its own with it before showing the code. */
    private long serverTime;

    // ---- the answers, the accounts the reader is kept apart from left out of the lists (not of the counts)
    private ArrayList<String> coming = new ArrayList<>();
    private ArrayList<String> waiting = new ArrayList<>();
    private ArrayList<String> maybe = new ArrayList<>();
    private int comingCount;
    private int waitingCount;
    private int maybeCount;
    private int noCount;
    /** Who proved their presence. */
    private ArrayList<String> present = new ArrayList<>();

    // ---- what concerns the account that reads it
    /** Its answer; {@code null} while it has not answered. */
    private enumEventAnswer myAnswer;
    private enumEventReminder myReminder = enumEventReminder.none;
    /** It answered « yes » and waits for a place. */
    private boolean myWaiting;
    /** It proved its presence. */
    private boolean myPresent;

    public modelGroupEvent() {
    }

    /** Is it over at this instant? */
    public boolean isPast(long now) {
        return now >= endsAt;
    }

    /** Is it going on at this instant? */
    public boolean isOngoing(long now) {
        return now >= startsAt && now < endsAt;
    }

    /** Is there no place left for a new « yes »? */
    public boolean isFull() {
        return places > 0 && comingCount >= places;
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

    public int getPlaces() {
        return places;
    }

    public void setPlaces(int places) {
        this.places = places;
    }

    public boolean isPresenceProof() {
        return presenceProof;
    }

    public void setPresenceProof(boolean presenceProof) {
        this.presenceProof = presenceProof;
    }

    public String getPresenceSecret() {
        return presenceSecret == null ? "" : presenceSecret;
    }

    public void setPresenceSecret(String presenceSecret) {
        this.presenceSecret = presenceSecret;
    }

    public long getPresenceStepMs() {
        return presenceStepMs;
    }

    public void setPresenceStepMs(long presenceStepMs) {
        this.presenceStepMs = presenceStepMs;
    }

    public long getServerTime() {
        return serverTime;
    }

    public void setServerTime(long serverTime) {
        this.serverTime = serverTime;
    }

    public List<String> getComing() {
        return coming == null ? List.of() : coming;
    }

    public void setComing(List<String> coming) {
        this.coming = new ArrayList<>(coming);
    }

    public List<String> getWaiting() {
        return waiting == null ? List.of() : waiting;
    }

    public void setWaiting(List<String> waiting) {
        this.waiting = new ArrayList<>(waiting);
    }

    public List<String> getMaybe() {
        return maybe == null ? List.of() : maybe;
    }

    public void setMaybe(List<String> maybe) {
        this.maybe = new ArrayList<>(maybe);
    }

    public int getComingCount() {
        return comingCount;
    }

    public void setComingCount(int comingCount) {
        this.comingCount = comingCount;
    }

    public int getWaitingCount() {
        return waitingCount;
    }

    public void setWaitingCount(int waitingCount) {
        this.waitingCount = waitingCount;
    }

    public int getMaybeCount() {
        return maybeCount;
    }

    public void setMaybeCount(int maybeCount) {
        this.maybeCount = maybeCount;
    }

    public int getNoCount() {
        return noCount;
    }

    public void setNoCount(int noCount) {
        this.noCount = noCount;
    }

    public List<String> getPresent() {
        return present == null ? List.of() : present;
    }

    public void setPresent(List<String> present) {
        this.present = new ArrayList<>(present);
    }

    public enumEventAnswer getMyAnswer() {
        return myAnswer;
    }

    public void setMyAnswer(enumEventAnswer myAnswer) {
        this.myAnswer = myAnswer;
    }

    public enumEventReminder getMyReminder() {
        return myReminder == null ? enumEventReminder.none : myReminder;
    }

    public void setMyReminder(enumEventReminder myReminder) {
        this.myReminder = myReminder;
    }

    public boolean isMyWaiting() {
        return myWaiting;
    }

    public void setMyWaiting(boolean myWaiting) {
        this.myWaiting = myWaiting;
    }

    public boolean isMyPresent() {
        return myPresent;
    }

    public void setMyPresent(boolean myPresent) {
        this.myPresent = myPresent;
    }
}
