/*
 *
 */
package com.projectt48.T6.model;

import java.io.Serial;
import java.io.Serializable;
import java.util.HashMap;

// TODO: Auto-generated Javadoc
public class modelCirclePurchase implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    // not final: Gson writes it when it reads the model, and JDK 26+ warns about (later refuses) a final field
    // written that way (JEP 500; HiF T6ModelsFinalFieldsTest)
    private HashMap<String, Boolean> purchaseNewReward = new HashMap<>();
    private String idCircle = "";
    private boolean circle = false;

    private boolean numberExtraUser = false;

    private boolean sizeExtraUser = false;

    private boolean numberUserConvers = false;

    private boolean liveConnections = false;

    private boolean timeDisplay = false;

    public modelCirclePurchase() {

    }

    public String getIdCircle() {
        return idCircle;
    }

    public void setIdCircle(String idCircle) {
        this.idCircle = idCircle;
    }

    public boolean isCircle() {
        return circle;
    }

    public void setCircle(boolean purchaseCircle) {
        circle = purchaseCircle;
    }

    public boolean isNumberExtraUser() {
        return numberExtraUser;
    }

    public void setNumberExtraUser(boolean purchaseNumber) {
        numberExtraUser = purchaseNumber;
    }

    public boolean isSizeExtraUser() {
        return sizeExtraUser;
    }

    public void setSizeExtraUser(boolean purchaseSize) {
        sizeExtraUser = purchaseSize;
    }

    public boolean isNumberUserConvers() {
        return numberUserConvers;
    }

    public void setNumberUserConvers(boolean purchaseNumberUserConvers) {
        this.numberUserConvers = purchaseNumberUserConvers;
    }

    public boolean isLiveConnections() {
        return liveConnections;
    }

    public void setLiveConnections(boolean purchaseLiveConnections) {
        this.liveConnections = purchaseLiveConnections;
    }

    public boolean isTimeDisplays() {
        return timeDisplay;
    }

    public void setTimeDisplays(boolean purchaseTime) {
        this.timeDisplay = purchaseTime;
    }

    public HashMap<String, Boolean> getPurchaseNewReward() {
        return purchaseNewReward;
    }

}
