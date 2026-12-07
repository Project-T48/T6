/*
 *
 */
package com.projectt48.T6.enums;

public enum enumRefMedia {
    simpleImage,
    simpleVideo,
    simpleSound,
    /** A location sent in a group (HiF CARTE.md §4.1): no file, HiF keeps it and hands it to the readers. */
    complexMap,
    /**
     * A survey of the group, as a card of the chat (HiF CONTENUS-CHAT.md): no file, the path is the survey's id; the
     * reader answers in the card.
     */
    complexSurvey,
    /** An event of the group, as a card of the chat: the path is the event's id; the reader registers in the card. */
    complexEvent,
    /** The results of a survey, the card HiF lays in the chat once when the survey closes: the path is its id. */
    complexSurveyResult

}
