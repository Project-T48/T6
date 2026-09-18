/*
 *
 */
package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumRefModuleVersion;
import com.projectt48.T6.enums.enumVersionType;

import java.io.Serializable;
import java.util.ArrayList;

// TODO: Auto-generated Javadoc
public class modelNew implements Serializable {

    private static final long serialVersionUID = 1L;

    String descGlobalNew = "", idNew = "";
    long date = 0L;
    boolean deprecated = true;
    String versionType = enumVersionType.release.getValue();

    ArrayList<modelExtraNews> listExtraNew = new ArrayList<>();

    enumRefModuleVersion moduleName = enumRefModuleVersion.T8android;

    public String getDescGlobalNew() {
        return descGlobalNew;
    }

    public void setDescGlobalNew(String descGlobalNew) {
        this.descGlobalNew = descGlobalNew;
    }

    public String getIdNew() {
        return idNew;
    }

    public void setIdNew(String idNew) {
        this.idNew = idNew;
    }

    public long getDate() {
        return date;
    }

    public void setDate(long date) {
        this.date = date;
    }

    public boolean isDeprecated() {
        return deprecated;
    }

    public void setDeprecated(boolean deprecated) {
        this.deprecated = deprecated;
    }

    public String getVersionType() {
        return versionType;
    }

    public void setVersionType(enumVersionType versionType) {
        this.versionType = versionType.getValue();
    }

    public enumRefModuleVersion getModuleName() {
        return moduleName;
    }

    public void setModuleName(enumRefModuleVersion moduleName) {
        this.moduleName = moduleName;
    }

    public ArrayList<modelExtraNews> getListExtraNew() {
        return listExtraNew;
    }

    public void setListExtraNew(ArrayList<modelExtraNews> listExtraNew) {
        this.listExtraNew = listExtraNew;
    }
}