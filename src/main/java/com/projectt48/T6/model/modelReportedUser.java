package com.projectt48.T6.model;

import java.io.Serializable;

/**
 * Where the reports put an account (HiF UNDERGROUND.md §6.2): the tier of its last fall among « Les déchus », as HiF
 * decided it. A temporary tier keeps the account among the fallen; the last one is the 13th circle.
 */
public class modelReportedUser implements Serializable {
    String idUserReported = "", idUserLastReport = "";
    Long lastDateReport = 0L;
    /** The falls counted since the count last started from zero, 0 for an account that never fell. */
    int falls = 0;
    /** The tier of the last fall, from 1 to {@link #tierCount}; 0 for an account that never fell. */
    int tier = 0;
    /** The number of tiers of this HiF at that fall: 3, 4 or 5. */
    int tierCount = 0;
    /** When the tier started, 0 if never. */
    long tierSince = 0L;
    /** When the tier ends, 0 if never. */
    long tierUntil = 0L;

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

    public Long getLastDateReport() {
        return lastDateReport;
    }

    public void setLastDateReport(Long lastDateReport) {
        this.lastDateReport = lastDateReport;
    }

    public int getFalls() {
        return falls;
    }

    public void setFalls(int falls) {
        this.falls = falls;
    }

    public int getTier() {
        return tier;
    }

    public void setTier(int tier) {
        this.tier = tier;
    }

    public int getTierCount() {
        return tierCount;
    }

    public void setTierCount(int tierCount) {
        this.tierCount = tierCount;
    }

    public long getTierSince() {
        return tierSince;
    }

    public void setTierSince(long tierSince) {
        this.tierSince = tierSince;
    }

    public long getTierUntil() {
        return tierUntil;
    }

    public void setTierUntil(long tierUntil) {
        this.tierUntil = tierUntil;
    }

    /** Is the account in a tier at this time, whichever it is? HiF then refuses every report about it. */
    public boolean isHeldAt(long now) {
        return tier > 0 && now < tierUntil;
    }

    /** Is the account in the last tier at this time: the 13th circle? */
    public boolean isBannedAt(long now) {
        return isHeldAt(now) && tier >= tierCount;
    }
}
