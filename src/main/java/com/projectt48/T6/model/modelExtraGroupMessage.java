package com.projectt48.T6.model;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * The type Model info group count.
 */
public class modelExtraGroupMessage implements Serializable {
    // not final: Gson writes it when it reads a group (HiF's snapshots), and JDK 26+ warns about (later refuses) a
    // final field written that way (JEP 500; HiF T6ModelsFinalFieldsTest)
    private ArrayList<modelMessageGroup> messageGroups = new ArrayList<>();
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
