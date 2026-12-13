package com.projectt48.T6.model;

import java.io.Serializable;

/**
 * An account found by the search of people (HiF SUIVIS-ESPACES.md S1, owner 2026-12-12), with where the one who
 * searched stands with it.
 *
 * @param idUser    the account
 * @param name      its public name
 * @param photo     the path of its photo, empty without one
 * @param signature its signature, empty without one
 * @param iFollow   the searcher following this account (accepted or waiting), {@code null} for none
 * @param followsMe this account following the searcher (accepted or waiting), {@code null} for none
 */
public record modelPersonFound(String idUser, String name, String photo, String signature, modelFollowRequest iFollow,
                               modelFollowRequest followsMe) implements Serializable {
}
