/*
 *
 */
package com.projectt48.T6.model;

import java.io.Serializable;

/**
 * The versions the server publishes for its modules.
 *
 * <p>A client compares these numbers with its own to know whether it is outdated — before opening a session,
 * otherwise it would discover its age through a refusal.
 *
 * <p>The field names follow exactly those of the answer of {@code selectVersion}: this is what makes it possible to
 * deserialise it without a mapping table. The client side named {@code versionNew} what the server calls {@code
 * versionNews} — so the reading never found this value and fell back on zero.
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
