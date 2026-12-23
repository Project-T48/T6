package com.projectt48.T6.model.identity;

import java.io.Serializable;

/**
 * The tier an account reached when it fell, which follows it from one HiF to another (UNDERGROUND.md §6.7; owner of HiF,
 * 2026-12-23): its master signs it in the public card and in the account copy, and the HiF where the account arrives or
 * visits applies it until its end. Absent for an account that owes nothing.
 *
 * @param falls     the falls counted since the count last started from zero, at least 1
 * @param tier      the tier reached, from 1 to {@code tierCount}
 * @param tierCount the number of tiers of the HiF where the account fell: the last one leads to the 13th circle
 * @param holdUntil when the tier ends
 */
public record modelIdentityFall(
        int falls,
        int tier,
        int tierCount,
        long holdUntil) implements Serializable {
}
