/*
 *
 */
package com.projectt48.T6.model;

import java.io.Serializable;
import java.util.ArrayList;

// TODO: Auto-generated Javadoc
public class modelUserRegistered implements Serializable {

    private static final long serialVersionUID = 1L;

    private String idUserRegistered = "", keyUserRegistered = "";
    private ArrayList<String> idUsersRequest = new ArrayList<>();

    public modelUserRegistered() {
    }

    public String getIdUserRegistered() {
        return idUserRegistered;
    }

    public void setIdUserRegistered(String idUserRegistered) {
        this.idUserRegistered = idUserRegistered;
    }

    public String getKeyUserRegistered() {
        return keyUserRegistered;
    }

    public void setKeyUserRegistered(String keyUserRegistered) {
        this.keyUserRegistered = keyUserRegistered;
    }

    public ArrayList<String> getIdUsersRequest() {
        return idUsersRequest;
    }

    public void setIdUsersRequest(ArrayList<String> idUsersRequest) {
        this.idUsersRequest = idUsersRequest;
    }
}
