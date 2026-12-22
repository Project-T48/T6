package com.projectt48.T6.model;

import java.io.Serializable;

public class modelUserExtra implements Serializable {
    String idUser = "", password = "", email = "";
    private Long dateInscription = 0L, dateNaissance = 0L;
    private boolean read13Circle = false;
    /** Hidden from the search of people (HiF SUIVIS-ESPACES.md S1); still reachable by the exact identifier. */
    private boolean hiddenFromSearch = false;

    public String getIdUser() {
        return idUser;
    }

    public void setIdUser(String idUser) {
        this.idUser = idUser;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getDateInscription() {
        return dateInscription;
    }

    /**
     * Sets the registration date.
     *
     * @param dateInscription the date inscription
     */
    public void setDateInscription(Long dateInscription) {
        this.dateInscription = dateInscription;
    }

    public boolean isRead13Circle() {
        return read13Circle;
    }

    public void setRead13Circle(boolean read13Circle) {
        this.read13Circle = read13Circle;
    }

    public boolean isHiddenFromSearch() {
        return hiddenFromSearch;
    }

    public void setHiddenFromSearch(boolean hiddenFromSearch) {
        this.hiddenFromSearch = hiddenFromSearch;
    }

    public Long getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(Long dateNaissance) {
        this.dateNaissance = dateNaissance;
    }
}
