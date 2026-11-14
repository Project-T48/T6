package com.projectt48.T6.model;

import java.io.Serializable;

public class modelReportedUser implements Serializable {
    String idUserReported = "", idUserLastReport = "";
    float numberReport = 0f;
    Long lastDateReport = 0L;
    /** The thirteenth circle as HiF decided it: 0 never banished, 1 to 3 temporary, 4 for good. */
    int banLevel = 0;
    /** When the current level was reached, 0 if never. */
    long bannedSince = 0L;
    /** When the banishment ends: {@link #FOREVER} for good, 0 if never banished. */
    long bannedUntil = 0L;

    /** The end of a banishment for good. */
    public static final long FOREVER = -1L;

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

    public int getBanLevel() {
        return banLevel;
    }

    public void setBanLevel(int banLevel) {
        this.banLevel = banLevel;
    }

    public long getBannedSince() {
        return bannedSince;
    }

    public void setBannedSince(long bannedSince) {
        this.bannedSince = bannedSince;
    }

    public long getBannedUntil() {
        return bannedUntil;
    }

    public void setBannedUntil(long bannedUntil) {
        this.bannedUntil = bannedUntil;
    }

    /** Is the account in the thirteenth circle at this time, as HiF decided? */
    public boolean isBannedAt(long now) {
        return bannedUntil == FOREVER || (banLevel > 0 && now < bannedUntil);
    }
}
