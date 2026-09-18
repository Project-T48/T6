/*
 *
 */
package com.projectt48.T6.model;

import java.io.Serializable;

/**
 * Les versions que le serveur publie pour ses modules.
 *
 * <p>Un client compare ces numéros aux siens pour savoir s'il est dépassé — avant d'ouvrir une
 * session, faute de quoi il découvrirait sa vétusté par un refus.
 *
 * <p>Les noms de champs suivent exactement ceux de la réponse de {@code selectVersion} : c'est ce
 * qui permet de la désérialiser sans table de correspondance. Le côté client nommait
 * {@code versionNew} ce que le serveur appelle {@code versionNews} — la lecture ne trouvait donc
 * jamais cette valeur et retombait sur zéro.
 */
public class modelVersionModule implements Serializable {

    private static final long serialVersionUID = 1L;

    int versionT8 = 0, versionNews = 0, versionCircle = 0;

    public int getVersionT8() {
        return versionT8;
    }

    public void setVersionT8(int versionT8) {
        this.versionT8 = versionT8;
    }

    public int getVersionNews() {
        return versionNews;
    }

    public void setVersionNews(int versionNews) {
        this.versionNews = versionNews;
    }

    public int getVersionCircle() {
        return versionCircle;
    }

    public void setVersionCircle(int versionCircle) {
        this.versionCircle = versionCircle;
    }
}
