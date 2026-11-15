/*
 *
 */
package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumAlertType;
import java.util.HashMap;
import java.io.Serializable;

// TODO: Auto-generated Javadoc
public class modelKeyPrivateUser implements Serializable {

    private volatile String keyUpdate = "", keySignal = "", keyGroup = "", keyDisconnectGroup = "", keyRegisteredUser = "", keyActionUserPrivateGroup = "";

    /** The key of the signals of the serverless groups (flag meshSignalWs). */
    private volatile String keyMesh = "";

    public String getKeyMesh() {
        return keyMesh;
    }

    public void setKeyMesh(String keyMesh) {
        this.keyMesh = keyMesh;
    }

    /** One key per kind of alert, by the name of the kind (enumAlertType). */
    private volatile HashMap<String, String> alertKeys = new HashMap<>();

    public HashMap<String, String> getAlertKeys() {
        return alertKeys;
    }

    public void setAlertKeys(HashMap<String, String> alertKeys) {
        this.alertKeys = alertKeys != null ? alertKeys : new HashMap<>();
    }

    /** The key of this kind of alert, or null if the server did not give it. */
    public String alertKey(enumAlertType type) {
        final HashMap<String, String> keys = alertKeys;
        return type == null || keys == null ? null : keys.get(type.name());
    }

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
