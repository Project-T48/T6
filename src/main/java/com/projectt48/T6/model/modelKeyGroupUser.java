/*
 *
 */
package com.projectt48.T6.model;

import java.io.Serializable;

// TODO: Auto-generated Javadoc
public class modelKeyGroupUser implements Serializable {

    private String idGroup = "", addKey = "", presCall = "", deletePresCall = "", messageKey = "",
            updateMessageKey = "";

    public String getAddKey() {
        return addKey;
    }

    public void setAddKey(String addKey) {
        this.addKey = addKey;
    }

    public String getPresCall() {
        return presCall;
    }

    public void setPresCall(String presCall) {
        this.presCall = presCall;
    }

    public String getDeletePresCall() {
        return deletePresCall;
    }

    public void setDeletePresCall(String deletePresCall) {
        this.deletePresCall = deletePresCall;
    }

    public String getMessageKey() {
        return messageKey;
    }

    public void setMessageKey(String messageKey) {
        this.messageKey = messageKey;
    }

    public String getIdGroup() {
        return idGroup;
    }

    public void setIdGroup(String idGroup) {
        this.idGroup = idGroup;
    }

    public String getUpdateMessageKey() {
        return updateMessageKey;
    }

    public void setUpdateMessageKey(String updateMessageKey) {
        this.updateMessageKey = updateMessageKey;
    }

}
