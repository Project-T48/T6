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
     * La photo de profil : la valeur est le chemin, relatif au serveur de ressources, d'un fichier
     * déjà déposé sous {@code RessourceUser/<idUser>/}. Ajoutée en dernier : l'ordre existant ne
     * bouge pas.
     */
    photo,
    /**
     * Hidden from the search of people (HiF SUIVIS-ESPACES.md S1, owner 2026-12-12): {@code true} or {@code false}.
     * The account stays reachable by its exact identifier.
     */
    hiddenFromSearch
}
