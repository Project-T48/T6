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

    // present on the client side only until now: the core takes the union, an email header is part of the contract on
    // both sides
    bannedUserGroup,

    AcceptUserGroup
}
