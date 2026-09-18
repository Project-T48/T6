/**
 *
 */
package com.projectt48.T6.model;

import java.io.Serializable;

// TODO: Auto-generated Javadoc
public class modelNbMessageGroupUser implements Serializable {

    private String idGroup = "", idUser = "";

    private int messageDay = 0, messageAll = 0;

    public modelNbMessageGroupUser() {

    }

    public final String getIdGroup() {
        return idGroup;
    }

    public final void setIdGroup(String idGroup) {
        this.idGroup = idGroup;
    }

    public final String getIdUser() {
        return idUser;
    }

    public final void setIdUser(String idUser) {
        this.idUser = idUser;
    }

    public final int getMessageDay() {
        return messageDay;
    }

    public final void setMessageDay(int messageDay) {
        this.messageDay = messageDay;
    }

    public final int getMessageAll() {
        return messageAll;
    }

    public final void setMessageAll(int messageAll) {
        this.messageAll = messageAll;
    }

}
