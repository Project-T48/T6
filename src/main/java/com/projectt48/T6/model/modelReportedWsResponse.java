package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumRefReport;

import java.io.Serializable;

public class modelReportedWsResponse implements Serializable {
    modelReportedUser reportedUser = new modelReportedUser();
    String idExtra = null;
    enumRefReport refReport = enumRefReport.user;

    public modelReportedUser getReportedUser() {
        return reportedUser;
    }

    public void setReportedUser(modelReportedUser reportedUser) {
        this.reportedUser = reportedUser;
    }

    public String getIdExtra() {
        return idExtra;
    }

    public void setIdExtra(String idExtra) {
        this.idExtra = idExtra;
    }

    public enumRefReport getRefReport() {
        return refReport;
    }

    public void setRefReport(enumRefReport refReport) {
        this.refReport = refReport;
    }
}
