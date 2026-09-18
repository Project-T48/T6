package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumWs;

import java.io.Serializable;

public class modelCompilNormalWsCall implements Serializable {

    private enumWs flag;
    private String model;
    private String specialKey;

    public String getSpecialKey() {
        return specialKey;
    }

    public void setSpecialKey(String specialKey) {
        this.specialKey = specialKey;
    }

    public enumWs getFlag() {
        return flag;
    }

    public void setFlag(enumWs flag) {
        this.flag = flag;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}
