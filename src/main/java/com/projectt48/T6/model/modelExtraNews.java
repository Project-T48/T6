package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumRefModuleVersion;

import java.io.Serializable;

public class modelExtraNews implements Serializable {
    enumRefModuleVersion moduleName = enumRefModuleVersion.T8android;
    long dateExtraNew = 0L;
    String idNew ="" ,nameExtraNew ="",descriptifExtraNew ="";

    public enumRefModuleVersion getModuleName() {
        return moduleName;
    }

    public void setModuleName(enumRefModuleVersion moduleName) {
        this.moduleName = moduleName;
    }

    public long getDateExtraNew() {
        return dateExtraNew;
    }

    public void setDateExtraNew(long dateExtraNew) {
        this.dateExtraNew = dateExtraNew;
    }

    public String getIdNew() {
        return idNew;
    }

    public void setIdNew(String idNew) {
        this.idNew = idNew;
    }

    public String getNameExtraNew() {
        return nameExtraNew;
    }

    public void setNameExtraNew(String nameExtraNew) {
        this.nameExtraNew = nameExtraNew;
    }

    public String getDescriptifExtraNew() {
        return descriptifExtraNew;
    }

    public void setDescriptifExtraNew(String descriptifExtraNew) {
        this.descriptifExtraNew = descriptifExtraNew;
    }
}
