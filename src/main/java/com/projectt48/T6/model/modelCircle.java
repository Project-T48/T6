/*
 *
 */
package com.projectt48.T6.model;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;

// TODO: Auto-generated Javadoc
public class modelCircle implements Serializable {

    /**
     * The Constant serialVersionUID.
     */

    @Serial
    private static final long serialVersionUID = 1L;

    private String name = "", img = "",

    idCircle = "";

    private int numberExtraUser = 0;

    private int sizeExtraUser = 0;

    private int numberUserConvers = 0;

    /** Real-time (WebSocket) connections to secondary HiF servers this circle's item gives (owner, 2026-11-17). */
    private int liveConnections = 0;

    private long timeDisplays = 0;

    private int nbItemCircle = 0;

    private int version = 0, lawLevel = 0;
    private float valueOfVote;
    private int pointEntry, priceArticle;
    private ArrayList<String> newReward = new ArrayList<>();
    private ArrayList<modelCircle> item = new ArrayList<>();

    public static long getSerialversionuid() {
        return serialVersionUID;
    }

    public final int getLawLevel() {
        return lawLevel;
    }

    public final void setLawLevel(int lawLevel) {
        this.lawLevel = lawLevel;
    }

    public ArrayList<modelCircle> getItem() {
        return item;
    }

    public void setItem(ArrayList<modelCircle> item) {
        this.item = item;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getIdCircle() {
        return idCircle;
    }

    public void setIdCircle(String idCircle) {
        this.idCircle = idCircle;
    }

    public int getNumberExtraUser() {
        return numberExtraUser;
    }

    public void setNumberExtraUser(int numberExtraUser) {
        this.numberExtraUser = numberExtraUser;
    }

    public int getSizeExtraUser() {
        return sizeExtraUser;
    }

    public void setSizeExtraUser(int sizeExtraUser) {
        this.sizeExtraUser = sizeExtraUser;
    }

    public int getNumberUserConvers() {
        return numberUserConvers;
    }

    public void setNumberUserConvers(int numberUserConvers) {
        this.numberUserConvers = numberUserConvers;
    }

    public int getLiveConnections() {
        return liveConnections;
    }

    public void setLiveConnections(int liveConnections) {
        this.liveConnections = liveConnections;
    }

    public long getTimeDisplays() {
        return timeDisplays;
    }

    public void setTimeDisplays(long timeDisplays) {
        this.timeDisplays = timeDisplays;
    }

    public int getNbItemCircle() {
        return nbItemCircle;
    }

    public void setNbItemCircle(int nbItemCircle) {
        this.nbItemCircle = nbItemCircle;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public float getValueOfVote() {
        return valueOfVote;
    }

    public void setValueOfVote(float valueOfVote) {
        this.valueOfVote = valueOfVote;
    }

    public int getPointEntry() {
        return pointEntry;
    }

    public void setPointEntry(int circlePointsEntry) {
        this.pointEntry = circlePointsEntry;
    }

    public int getPriceArticle() {
        return priceArticle;
    }

    public void setPriceArticle(int priceArticle) {
        this.priceArticle = priceArticle;
    }

    public ArrayList<String> getNewReward() {
        return newReward;
    }

    public void setNewReward(ArrayList<String> newReward) {
        this.newReward = newReward;
    }

}
