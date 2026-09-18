/*
 *
 */
package com.projectt48.T6.model;

import java.io.Serializable;

// TODO: Auto-generated Javadoc
public class modelUpdateMessage implements Serializable {
    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private String idUser = "", newMessage = "";
    private long date = 0L;

    public modelUpdateMessage() {

    }

    public String getNewMessage() {
        return newMessage;
    }

    public void setNewMessage(String newMessage) {
        this.newMessage = newMessage;
    }

    public String getIdUser() {
        return idUser;
    }

    public void setIdUser(String idUser) {
        this.idUser = idUser;
    }

    public long getDate() {
        return date;
    }

    public void setDate(long date) {
        this.date = date;
    }

}
