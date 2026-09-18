package com.projectt48.T6.model;


import java.io.Serializable;
import java.util.HashMap;

public class modelRemovedUserForGroupWs implements Serializable {

    private String idUser;
    private HashMap<String, modelExtraGroupUser> groupsRemoved;

    public HashMap<String, modelExtraGroupUser> getGroupsRemoved() {
        return groupsRemoved;
    }

    public void setGroupsRemoved(HashMap<String, modelExtraGroupUser> groupsRemoved) {
        this.groupsRemoved = groupsRemoved;
    }

    public void setGroupsRemoved(String idGroup, modelExtraGroupUser groupsRemoved) {
        this.groupsRemoved.put(idGroup, groupsRemoved);
    }

    public String getIdUser() {
        return idUser;
    }

    public void setIdUser(String idUser) {
        this.idUser = idUser;
    }

}