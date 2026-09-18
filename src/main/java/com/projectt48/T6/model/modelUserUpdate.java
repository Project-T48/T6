/*
 *
 */
package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumRefUserUpdate;

import java.io.Serializable;

// TODO: Auto-generated Javadoc
public class modelUserUpdate implements Serializable {

    private String idUser = "";

    private enumRefUserUpdate refUpdate;

    private String valueUpdate = "", keyForUpdate = "";

    public modelUserUpdate() {
    }

    public String getIdUser() {
        return idUser;
    }

    public void setIdUser(String idUser) {
        this.idUser = idUser;
    }

    public enumRefUserUpdate getRefUpdate() {
        return refUpdate;
    }

    public void setRefUpdate(enumRefUserUpdate refUpdate) {
        this.refUpdate = refUpdate;
    }

    public String getValueUpdate() {
        return valueUpdate;
    }

    public void setValueUpdate(String valueUpdate) {
        this.valueUpdate = valueUpdate;
    }

    public String getKeyForUpdate() {
        return keyForUpdate;
    }

    public void setKeyForUpdate(String keyForUpdate) {
        this.keyForUpdate = keyForUpdate;
    }

}
