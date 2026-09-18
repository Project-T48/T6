package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumWs;
import org.jspecify.annotations.Nullable;

import java.io.Serializable;
import java.util.ArrayList;

public class modelInfoWs implements Serializable {
    private enumWs flag;
    private String codeVersion, numberVersion;
    private Long date;

    private @Nullable ArrayList<modelUserWs> usersWs = null;

    public enumWs getFlag() {
        return flag;
    }

    public void setFlag(enumWs flag) {
        this.flag = flag;
    }

    public String getCodeVersion() {
        return codeVersion;
    }

    public void setCodeVersion(String codeVersion) {
        this.codeVersion = codeVersion;
    }

    public String getNumberVersion() {
        return numberVersion;
    }

    public void setNumberVersion(String numberVersion) {
        this.numberVersion = numberVersion;
    }

    public Long getDate() {
        return date;
    }

    public void setDate(Long date) {
        this.date = date;
    }

    public ArrayList<modelUserWs> getUsersWs() {
        return usersWs;
    }

    public void setUsersWs(ArrayList<modelUserWs> usersWs) {
        this.usersWs = usersWs;
    }
}
