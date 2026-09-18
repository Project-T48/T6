/*
 *
 */
package com.projectt48.T6.enums;

import java.io.Serializable;

// TODO: Auto-generated Javadoc
public enum enumEmailHeader implements Serializable {

    newCompte,

    modifCompte,

    contactDev,

    reportUserOrMedia,

    insertGroupSuivi,

    insertNewGroup,

    // présentes côté client seulement jusqu'ici : le core prend l'union, un en-tête d'email
    // fait partie du contrat des deux côtés
    bannedUserGroup,

    AcceptUserGroup
}
