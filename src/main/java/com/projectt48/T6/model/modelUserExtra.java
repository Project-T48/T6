package com.projectt48.T6.model;

import java.io.Serializable;

public class modelUserExtra implements Serializable {
    String idUser = "", password = "", email = "";
    private Long dateInscription = 0L, dateNaissance = 0L;
    private boolean read13Circle = false;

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
     * Sets date inscription.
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

    public Long getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(Long dateNaissance) {
        this.dateNaissance = dateNaissance;
    }
}
