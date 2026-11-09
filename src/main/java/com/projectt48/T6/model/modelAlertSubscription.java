package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumAlertType;

import java.io.Serializable;

/**
 * A session asks to receive, or no longer receive, the alerts of one kind (flag {@code alertSubscriptionWs}). The request
 * is signed with the key of that kind, like the other actions of an account. Only a weak kind may be declined: HiF
 * ignores the request for a strong one.
 *
 * @param type    the kind
 * @param receive true to receive it again, false to decline it
 */
public record modelAlertSubscription(enumAlertType type, boolean receive) implements Serializable {
}
