/*
 *
 */
package com.projectt48.T6.model;

import java.io.Serializable;

// TODO: Auto-generated Javadoc
public class modelKeyPrivateUser implements Serializable {

    private volatile String keyUpdate = "", keySignal = "", keyGroup = "", keyDisconnectGroup = "", keyRegisteredUser = "", keyActionUserPrivateGroup = "";

    public String getKeyGroup() {
        return keyGroup;
    }

    public void setKeyGroup(String keyGroup) {
        this.keyGroup = keyGroup;
    }

    public String getKeySignal() {
        return keySignal;
    }

    public void setKeySignal(String keySignal) {
        this.keySignal = keySignal;
    }

    public String getKeyUpdate() {
        return keyUpdate;
    }

    public void setKeyUpdate(String keyUpdate) {
        this.keyUpdate = keyUpdate;
    }

    public String getKeyRegisteredUser() {
        return keyRegisteredUser;
    }

    public void setKeyRegisteredUser(String keyRegisteredUser) {
        this.keyRegisteredUser = keyRegisteredUser;
    }

    public String getKeyActionUserPrivateGroup() {
        return keyActionUserPrivateGroup;
    }

    public void setKeyActionUserPrivateGroup(String keyActionUserPrivateGroup) {
        this.keyActionUserPrivateGroup = keyActionUserPrivateGroup;
    }

    public String getKeyDisconnectGroup() {
        return keyDisconnectGroup;
    }

    public void setKeyDisconnectGroup(String keyDisconnectGroup) {
        this.keyDisconnectGroup = keyDisconnectGroup;
    }
}
