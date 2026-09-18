package com.projectt48.T6.model;

import java.io.Serializable;

public class modelReportedUser implements Serializable {
    String idUserReported = "", idUserLastReport = "";
    float numberReport = 0f;
    Long lastDateReport = 0L;

    public String getIdUserReported() {
        return idUserReported;
    }

    public void setIdUserReported(String idUserReported) {
        this.idUserReported = idUserReported;
    }

    public String getIdUserLastReport() {
        return idUserLastReport;
    }

    public void setIdUserLastReport(String idUserLastReport) {
        this.idUserLastReport = idUserLastReport;
    }

    public float getNumberReport() {
        return numberReport;
    }

    public void setNumberReport(float numberReport) {
        this.numberReport = numberReport;
    }

    public Long getLastDateReport() {
        return lastDateReport;
    }

    public void setLastDateReport(Long lastDateReport) {
        this.lastDateReport = lastDateReport;
    }
}
