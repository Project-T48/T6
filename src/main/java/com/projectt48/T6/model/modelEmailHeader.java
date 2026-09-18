/*
 *
 */
package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumEmailHeader;

import java.io.Serializable;
import java.util.ArrayList;

// TODO: Auto-generated Javadoc
public class modelEmailHeader implements Serializable {

    private String idUser = "", header = "", footer = "";

    private Long date = 0L;

    private enumEmailHeader emailHeader;

    private ArrayList<String> emailContact = new ArrayList<>();

    public modelEmailHeader() {

    }

    public String getIdUser() {
        return idUser;
    }

    public void setIdUser(String idUser) {
        this.idUser = idUser;
    }

    public ArrayList<String> getEmailContact() {
        return emailContact;
    }

    public void setEmailContact(ArrayList<String> emailContact) {
        this.emailContact = emailContact;
    }

    public String getHeader() {
        return header;
    }

    public void setHeader(String header) {
        this.header = header;
    }

    public String getFooter() {
        return footer;
    }

    public void setFooter(String footer) {
        this.footer = footer;
    }

    public Long getDate() {
        return date;
    }

    public void setDate(Long date) {
        this.date = date;
    }

    public enumEmailHeader getEmailHeader() {
        return emailHeader;
    }

    public void setEmailHeader(enumEmailHeader emailHeader) {
        this.emailHeader = emailHeader;
    }
}