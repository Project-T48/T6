package com.projectt48.T6.model;


import com.projectt48.T6.enums.enumRefActionGroupSuivi;

import java.io.Serializable;

public class modelRequestGroupUserWs implements Serializable {
    private enumRefActionGroupSuivi refActionGroupSuivi = enumRefActionGroupSuivi.request;
    private String idGroup = "", idUserCreatorRequest = "", idUserInsert = "", keyRequestGroupUserWs = "";

    public String getIdUserCreatorRequest() {
        return idUserCreatorRequest;
    }

    public void setIdUserCreatorRequest(String idUserCreatorRequest) {
        this.idUserCreatorRequest = idUserCreatorRequest;
    }

    public String getIdUserInsert() {
        return idUserInsert;
    }

    public void setIdUserInsert(String idUserInsert) {
        this.idUserInsert = idUserInsert;
    }

    public String getKeyRequestGroupUserWs() {
        return keyRequestGroupUserWs;
    }

    public void setKeyRequestGroupUserWs(String keyRequestGroupUserWs) {
        this.keyRequestGroupUserWs = keyRequestGroupUserWs;
    }

    public enumRefActionGroupSuivi getRefActionGroupSuivi() {
        return refActionGroupSuivi;
    }

    public void setRefActionGroupSuivi(enumRefActionGroupSuivi refActionGroupSuivi) {
        this.refActionGroupSuivi = refActionGroupSuivi;
    }

    public String getIdGroup() {
        return idGroup;
    }

    public void setIdGroup(String idGroup) {
        this.idGroup = idGroup;
    }
}
