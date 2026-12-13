package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumWs;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * The type Model message group.
 */
public class modelMessageGroup implements Serializable {

    /**
     * The key message.
     */
    private String idUser = "";
    private String /**
     * The Message.
     */
            message = "";
    private String /**
     * The Id message.
     */
            idMessage = "";
    /**
     * The Media content compile.
     */
    private String /**
     * The Id group.
     */
            idGroup = "";
    private String /**
     * The Tag.
     */
            keyMessage = "";

    /**
     * The date.
     */
    private long date = 0L;

    /**
     * The points of the message: the weighted votes it received, two decimals (POINTS-V2.md §2).
     */
    private double points = 0;
    /**
     * The obsolete.
     */
    private boolean playAnimation = false, /**
     * The Display media content.
     */
    displayMediaContent = false, /**
     * The Download.
     */
    download = false, /**
     * The User voted.
     */
    userVoted = false, /**
     * The User reported.
     */
    userReported = false,

    obsolete = false;

    /**
     * The tag message.
     */
    private enumWs tagMessage;

    /**
     * The updates.
     */
    private ArrayList<modelUpdateMessage> updates = new ArrayList<>();

    private ArrayList<modelMediaSend> mediaSends = new ArrayList<>();

    /**
     * The form of the message (HiF FORMATS.md, owner 2026-12-13): a text card, before/after, a voice note…, hidden
     * behind a warning or opened once; {@code null} for a classic message, as every message written before.
     */
    private com.projectt48.T6.model.format.modelMessageFormat format;

    public com.projectt48.T6.model.format.modelMessageFormat getFormat() {
        return format;
    }

    public void setFormat(com.projectt48.T6.model.format.modelMessageFormat format) {
        this.format = format;
    }


    /**
     * Instantiates a new model message group.
     */
    public modelMessageGroup() {

    }

    /**
     * Gets the message.
     *
     * @return the message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * Sets the message.
     *
     * @param message the new message
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Gets the id user.
     *
     * @return the id user
     */
    public String getIdUser() {
        return this.idUser;
    }

    /**
     * Sets the id user.
     *
     * @param idUser the new id user
     */
    public void setIdUser(String idUser) {
        this.idUser = idUser;
    }

    /**
     * Gets the id message.
     *
     * @return the id message
     */
    public String getIdMessage() {
        return idMessage;
    }

    /**
     * Sets the id message.
     *
     * @param idMessage the new id message
     */
    public void setIdMessage(String idMessage) {
        this.idMessage = idMessage;
    }

    /**
     * Gets the date.
     *
     * @return the date
     */
    public long getDate() {
        return this.date;
    }

    /**
     * Sets the date.
     *
     * @param dateTime the new date
     */
    public void setDate(long dateTime) {
        this.date = dateTime;
    }

    /**
     * Gets the points message.
     *
     * @return the points message
     */
    public double getPoints() {
        return points;
    }

    /**
     * Sets the points message.
     *
     * @param pointsMessage the new points message
     */
    public void setPoints(double pointsMessage) {
        this.points = pointsMessage;
    }

    /**
     * Checks if is play animation.
     *
     * @return true, if is play animation
     */
    public boolean isPlayAnimation() {
        return playAnimation;
    }

    /**
     * Sets the play animation.
     *
     * @param playAnimation the new play animation
     */
    public void setPlayAnimation(boolean playAnimation) {
        this.playAnimation = playAnimation;
    }

    /**
     * Checks if is display media content.
     *
     * @return true, if is display media content
     */
    public boolean isDisplayMediaContent() {
        return displayMediaContent;
    }

    /**
     * Sets the display media content.
     *
     * @param displayMediaContent the new display media content
     */
    public void setDisplayMediaContent(boolean displayMediaContent) {
        this.displayMediaContent = displayMediaContent;
    }

    /**
     * Gets the id group.
     *
     * @return the id group
     */
    public String getIdGroup() {
        return idGroup;
    }

    /**
     * Sets the id group.
     *
     * @param idGroup the new id group
     */
    public void setIdGroup(String idGroup) {
        this.idGroup = idGroup;
    }

    /**
     * Checks if is download.
     *
     * @return true, if is download
     */
    public boolean isDownload() {
        return download;
    }

    /**
     * Sets the download.
     *
     * @param download the new download
     */
    public void setDownload(boolean download) {
        this.download = download;
    }


    /**
     * Gets the key message.
     *
     * @return the key message
     */
    public String getKeyMessage() {
        return keyMessage;
    }

    /**
     * Sets the key message.
     *
     * @param keyMessage the new key message
     */
    public void setKeyMessage(String keyMessage) {
        this.keyMessage = keyMessage;
    }

    /**
     * Checks if is user voted.
     *
     * @return true, if is user voted
     */
    public boolean isUserVoted() {
        return userVoted;
    }

    /**
     * Sets the user voted.
     *
     * @param userVoted the new user voted
     */
    public void setUserVoted(boolean userVoted) {
        this.userVoted = userVoted;
    }

    /**
     * Checks if is user reported.
     *
     * @return true, if is user reported
     */
    public boolean isUserReported() {
        return userReported;
    }

    /**
     * Sets the user reported.
     *
     * @param userReported the new user reported
     */
    public void setUserReported(boolean userReported) {
        this.userReported = userReported;
    }

    /**
     * Gets the updates.
     *
     * @return the updates
     */
    public ArrayList<modelUpdateMessage> getUpdates() {
        return updates;
    }

    /**
     * Sets the updates.
     *
     * @param updates the new updates
     */
    public void setUpdates(ArrayList<modelUpdateMessage> updates) {
        this.updates = updates;
    }

    public void setUpdate(modelUpdateMessage update) {
        if (updates == null) updates = new ArrayList<>();
        updates.add(update);
    }

    /**
     * Checks if is obsolete.
     *
     * @return true, if is obsolete
     */
    public boolean isObsolete() {
        return obsolete;
    }

    /**
     * Sets the obsolete.
     *
     * @param obsolete the new obsolete
     */
    public void setObsolete(boolean obsolete) {
        this.obsolete = obsolete;
    }

    /**
     * Gets the tag message.
     *
     * @return the tag message
     */
    public enumWs getTagMessage() {
        return tagMessage;
    }

    /**
     * Sets the tag message.
     *
     * @param tagMessage the new tag message
     */
    public void setTagMessage(enumWs tagMessage) {
        this.tagMessage = tagMessage;
    }

    public ArrayList<modelMediaSend> getMediaSends() {
        return mediaSends;
    }

    public void setMediaSends(ArrayList<modelMediaSend> mediaSends) {
        this.mediaSends = mediaSends;
    }
}
