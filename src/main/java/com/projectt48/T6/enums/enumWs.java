/*
 *
 */
package com.projectt48.T6.enums;

// TODO: Auto-generated Javadoc
public enum enumWs {
    notificationMessageWs,
    notificationUpdateUser,
    notificationReportWs,
    notificationActionSpecialGroupWs,
    notificationNewGroupWs,
    notificationPointMessageAddWs,
    notificationUpdateMessageWs,
    normalExitWs,
    failureExitWs,
    presCallMessageWs,
    removePresCallMessageWs,
    registeredPrivateKeyWs,
    registeredGroupsAndKeysWs,
    notificationDisconnectToGroups,
    registeredUserWs,
    /**
     * Server to client only: a message was deleted. The payload is a {@code modelDeletedWs} whose
     * {@code idMessage} is set. A client never sends it: HiF ignores it.
     */
    notificationDeleteMessageWs,
    /**
     * Server to client only: a group was deleted. The payload is a {@code modelDeletedWs} whose
     * {@code idMessage} is {@code null}. A client never sends it: HiF ignores it.
     */
    notificationDeleteGroupWs,
    /** An alert of the events channel, signed with the key of its kind (modelAlert). */
    alertWs,
    /** A session receives again, or declines, the alerts of a weak kind (modelAlertSubscription). */
    alertSubscriptionWs,
    /**
     * The putting in contact of two members of a serverless group (HiF SANS-SERVEUR.md §4, modelMeshSignal): HiF checks
     * the charter it carries, fills the sender and passes it to the addressee, keeping nothing.
     */
    meshSignalWs
}
