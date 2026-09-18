package com.projectt48.T6.model;


import java.io.Serializable;

public class modelPrivateKeyWs implements Serializable {

    private String idUser = null;
    private modelKeyPrivateUser privateKey = null;

    public String getIdUser() {
        return idUser;
    }

    public void setIdUser(String idUser) {
        this.idUser = idUser;
    }

    public modelKeyPrivateUser getPrivateKey() {
        return privateKey;
    }

    public void setPrivateKey(modelKeyPrivateUser privateKey) {
        this.privateKey = privateKey;
    }
}
