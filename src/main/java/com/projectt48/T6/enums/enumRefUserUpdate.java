/*
 *
 */
package com.projectt48.T6.enums;

// TODO: Auto-generated Javadoc
public enum enumRefUserUpdate {

    name,

    signature,

    read13Circle,

    /**
     * The profile photo: the value is the path, relative to the resource server, of a file already uploaded under
     * {@code RessourceUser/<idUser>/}. Added last: the existing order does not move.
     */
    photo,
    /**
     * Hidden from the search of people (HiF SUIVIS-ESPACES.md S1, owner 2026-12-12): {@code true} or {@code false}.
     * The account stays reachable by its exact identifier.
     */
    hiddenFromSearch
}
