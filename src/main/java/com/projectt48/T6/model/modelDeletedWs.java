package com.projectt48.T6.model;

import org.jspecify.annotations.Nullable;

import java.io.Serializable;

/**
 * What HiF announces on the stream when a message or a group has been deleted
 * ({@code enumWs.notificationDeleteMessageWs} and {@code enumWs.notificationDeleteGroupWs}).
 *
 * <p>It carries identifiers only, never the content of what was deleted. A client that receives it
 * drops the message (or the group and everything it holds) from its memory and from its screens; the
 * files of the deleted item answer 404 from then on.
 */
public class modelDeletedWs implements Serializable {

    private String idGroup;
    private @Nullable String idMessage;
    private String idUser;
    private Long date;

    /**
     * @return the group the message belonged to, or the group that was deleted
     */
    public String getIdGroup() {
        return idGroup;
    }

    public void setIdGroup(String idGroup) {
        this.idGroup = idGroup;
    }

    /**
     * @return the deleted message, or {@code null} when the whole group was deleted
     */
    public @Nullable String getIdMessage() {
        return idMessage;
    }

    public void setIdMessage(@Nullable String idMessage) {
        this.idMessage = idMessage;
    }

    /**
     * @return the author of the deleted message, or the creator of the deleted group (the only
     * accounts allowed to delete them)
     */
    public String getIdUser() {
        return idUser;
    }

    public void setIdUser(String idUser) {
        this.idUser = idUser;
    }

    /**
     * @return the moment the server deleted it, in milliseconds since the epoch
     */
    public Long getDate() {
        return date;
    }

    public void setDate(Long date) {
        this.date = date;
    }
}
