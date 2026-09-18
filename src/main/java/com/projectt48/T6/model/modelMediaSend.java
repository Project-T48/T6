package com.projectt48.T6.model;

import java.io.Serializable;

/**
 * The type Model media content send.
 */
public class modelMediaSend implements Serializable {

    private int position = 0, pourcent = 0;
    private long date = 0L;
    private modelMedia mediaSelectedBrut;
    private String idSend;

    /**
     * Instantiates a new Model media content send.
     */
    public modelMediaSend() {
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public int getPourcent() {
        return pourcent;
    }

    public void setPourcent(int pourcent) {
        this.pourcent = pourcent;
    }

    public long getDate() {
        return date;
    }

    public void setDate(long date) {
        this.date = date;
    }

    public modelMedia getMediaSelectedBrut() {
        return mediaSelectedBrut;
    }

    public void setMediaSelectedBrut(modelMedia mediaSelectedBrut) {
        this.mediaSelectedBrut = mediaSelectedBrut;
    }

    public String getIdSend() {
        return idSend;
    }

    public void setIdSend(String idSend) {
        this.idSend = idSend;
    }
}
