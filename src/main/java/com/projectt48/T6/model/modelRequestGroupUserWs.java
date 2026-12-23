package com.projectt48.T6.model;


import com.projectt48.T6.enums.enumRefActionGroupSuivi;

import java.io.Serializable;

public class modelRequestGroupUserWs implements Serializable {
    private enumRefActionGroupSuivi refActionGroupSuivi = enumRefActionGroupSuivi.request;
    private String idGroup = "", idUserCreatorRequest = "", idUserInsert = "", keyRequestGroupUserWs = "";
    private String reason;

    /**
     * Why the account was banned or taken out, {@code null} when nothing was written (HiF BANNISSEMENTS.md). HiF writes
     * it from its history; what a client sends here is not read.
     */
    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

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
