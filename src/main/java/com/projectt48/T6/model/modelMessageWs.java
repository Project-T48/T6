package com.projectt48.T6.model;


import java.io.Serializable;

public class modelMessageWs implements Serializable {

    private String idUser;
    private modelMessageGroup message;
    private modelNbMessageGroupUser nbMessageGroupUser;

    private modelExtraGroupMessage group ;

    public String getIdUser() {
        return idUser;
    }

    public void setIdUser(String idUser) {
        this.idUser = idUser;
    }

    public modelExtraGroupMessage getGroup() {
        return group;
    }

    public void setGroup(modelExtraGroupMessage group) {
        this.group = group;
    }

    public modelMessageGroup getMessage() {
        return message;
    }

    public void setMessage(modelMessageGroup message) {
        this.message = message;
    }

    public modelNbMessageGroupUser getNbMessageGroupUser() {
        return nbMessageGroupUser;
    }

    public void setNbMessageGroupUser(modelNbMessageGroupUser nbMessageGroupUser) {
        this.nbMessageGroupUser = nbMessageGroupUser;
    }

}
