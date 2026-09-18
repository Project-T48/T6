/*
 *
 */
package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumRefActionGroupSuivi;

import java.io.Serializable;

/**
 * La demande d'un utilisateur envers un groupe : rejoindre, être accepté, être banni.
 *
 * <p>Elle accompagne le groupe dans la réponse de {@code selectGroupSuivi} sans s'y confondre —
 * un même groupe est vu différemment selon l'utilisateur qui le demande.
 */
public class modelRequestGroup implements Serializable {

    private static final long serialVersionUID = 1L;

    private String idUserRequest = "", idGroup = "";
    private long dateRequest = 0L;
    private enumRefActionGroupSuivi refActionGroupSuivi = enumRefActionGroupSuivi.never;

    public String getIdUserRequest() {
        return idUserRequest;
    }

    public void setIdUserRequest(String idUserRequest) {
        this.idUserRequest = idUserRequest;
    }

    public String getIdGroup() {
        return idGroup;
    }

    public void setIdGroup(String idGroup) {
        this.idGroup = idGroup;
    }

    public long getDateRequest() {
        return dateRequest;
    }

    public void setDateRequest(long dateRequest) {
        this.dateRequest = dateRequest;
    }

    public enumRefActionGroupSuivi getRefActionGroupSuivi() {
        return refActionGroupSuivi;
    }

    public void setRefActionGroupSuivi(enumRefActionGroupSuivi refActionGroupSuivi) {
        this.refActionGroupSuivi = refActionGroupSuivi;
    }
}
