package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumRefActionGroupSuivi;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class modelExtraGroupUser implements Serializable {
    private HashMap<String, enumRefActionGroupSuivi> mapUserAndStatus = new HashMap<>();
    private int nbUser = 0;
    private String lastUserMessage = "", lastUserConnected = "", lastUserDisconnected = "", lastUserSend = "";


    /**
     * Gets last user message.
     *
     * @return the last user message
     */
    public String getLastUserMessage() {
        return lastUserMessage;
    }

    /**
     * Sets last user message.
     *
     * @param lastUserMessage the last user message
     */
    public void setLastUserMessage(String lastUserMessage) {
        this.lastUserMessage = lastUserMessage;
    }

    /**
     * Gets last user connected.
     *
     * @return the last user connected
     */
    public String getLastUserConnected() {
        return lastUserConnected;
    }

    /**
     * Sets last user connected.
     *
     * @param lastUserConnected the last user connected
     */
    public void setLastUserConnected(String lastUserConnected) {
        this.lastUserConnected = lastUserConnected;
    }

    /**
     * Gets last user disconnected.
     *
     * @return the last user disconnected
     */
    public String getLastUserDisconnected() {
        return lastUserDisconnected;
    }

    /**
     * Sets last user disconnected.
     *
     * @param lastUserDisconnected the last user disconnected
     */
    public void setLastUserDisconnected(String lastUserDisconnected) {
        this.lastUserDisconnected = lastUserDisconnected;
    }

    /**
     * Gets nb message.
     *
     * @return the nb message
     */

    /**
     * Gets nb user.
     *
     * @return the nb user
     */
    public int getNbUser() {
        return nbUser;
    }

    /**
     * Sets nb user.
     *
     * @param nbUser the nb user
     */
    public void setNbUser(int nbUser) {
        this.nbUser = nbUser;
    }

    /**
     * Gets last user send.
     *
     * @return the last user send
     */
    public String getLastUserSend() {
        return lastUserSend;
    }

    /**
     * Sets last user send.
     *
     * @param lastUserSend the last user send
     */
    public void setLastUserSend(String lastUserSend) {
        this.lastUserSend = lastUserSend;
    }


    public HashMap<String, enumRefActionGroupSuivi> getMapUserAndStatus() {
        return mapUserAndStatus;
    }

    public synchronized void setMapUserAndStatus(HashMap<String, enumRefActionGroupSuivi> mapUserAndStatus) {
        this.mapUserAndStatus = mapUserAndStatus;
    }

    // the table is read and written from several threads on the server side: accesses go through the monitor
    public synchronized enumRefActionGroupSuivi getUserStatus(String idUser) {
        final enumRefActionGroupSuivi status = mapUserAndStatus.get(idUser);
        return status != null ? status : enumRefActionGroupSuivi.never;
    }

    public synchronized void setUserAndStatus(String userAuthorized, enumRefActionGroupSuivi enumRefActionGroupSuivi) {
        this.mapUserAndStatus.put(userAuthorized, enumRefActionGroupSuivi);
    }

    public synchronized ArrayList<String> getListUserForStatus(enumRefActionGroupSuivi refActionGroupSuivi) {
        ArrayList<String> idUser = new ArrayList<>();

        for (Map.Entry<String, enumRefActionGroupSuivi> entry : this.mapUserAndStatus.entrySet()) {
            if (refActionGroupSuivi == entry.getValue()) idUser.add(entry.getKey());
        }
        return idUser;
    }

}
