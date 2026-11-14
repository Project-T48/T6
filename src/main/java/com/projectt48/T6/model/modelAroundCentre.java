package com.projectt48.T6.model;

import java.io.Serializable;

/**
 * Where « autour de moi » looked (route {@code selectGroupsAround}, HiF APRES-TESTS.md §1).
 *
 * @param latitude  the centre
 * @param longitude the centre
 * @param precise   the precise position the user chose to send; false for the city of their IP
 * @param radius    in kilometres: 5, 20, 50 or 100
 */
public record modelAroundCentre(double latitude, double longitude, boolean precise, int radius) implements Serializable {
}
