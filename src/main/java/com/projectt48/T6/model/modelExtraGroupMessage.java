package com.projectt48.T6.model;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * The type Model info group count.
 */
public class modelExtraGroupMessage implements Serializable {
    private final ArrayList<modelMessageGroup> messageGroups = new ArrayList<>();
    private int nbMessage = 0;

    public int getNbMessage() {
        return nbMessage;
    }

    /**
     * Sets nb message.
     *
     * @param nbMessage the nb message
     */
    public void setNbMessage(int nbMessage) {
        this.nbMessage = nbMessage;
    }

    public ArrayList<modelMessageGroup> getMessageGroups() {
        return messageGroups;
    }

    public synchronized void setMessageGroups(ArrayList<modelMessageGroup> messageGroups) {
        this.messageGroups.addAll(messageGroups);
    }

    public synchronized void setMessageGroups(modelMessageGroup messageGroup) {
        this.messageGroups.add(messageGroup);
    }

}
