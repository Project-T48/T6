package com.projectt48.T6.model;


import java.io.Serializable;
import java.util.ArrayList;

public class modelRegisteredGroupsWs implements Serializable {

    private ArrayList<modelKeyGroupUser> modelKeyUserGroup;

    private ArrayList<modelNbMessageGroupUser> nbMessageGroupUsers;

    private ArrayList<modelGroup> registeredGroups;

    public ArrayList<modelKeyGroupUser> getModelKeyUserGroup() {
        return modelKeyUserGroup;
    }

    public void setModelKeyUserGroup(ArrayList<modelKeyGroupUser> modelKeyUserGroup) {
        this.modelKeyUserGroup = modelKeyUserGroup;
    }

    public ArrayList<modelNbMessageGroupUser> getNbMessageGroupUsers() {
        return nbMessageGroupUsers;
    }

    public void setNbMessageGroupUsers(ArrayList<modelNbMessageGroupUser> nbMessageGroupUsers) {
        this.nbMessageGroupUsers = nbMessageGroupUsers;
    }

    public ArrayList<modelGroup> getRegisteredGroups() {
        return registeredGroups;
    }

    public void setRegisteredGroups(ArrayList<modelGroup> registeredGroups) {
        this.registeredGroups = registeredGroups;
    }
}
