package com.projectt48.T6.model;


import com.projectt48.T6.enums.enumRefMedia;

import java.io.Serializable;

public class modelMedia implements Serializable {
    private String name = "";
    private String path = "";
    private String extension = "";
    private Long size = 0L;
    private enumRefMedia mediaType = enumRefMedia.simpleImage;

    public String getExtension() {
        return extension;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public Long getSize() {
        return size;
    }

    public void setSize(Long size) {
        this.size = size;
    }

    public enumRefMedia getMediaType() {
        return mediaType;
    }

    public void setMediaType(enumRefMedia mediaType) {
        this.mediaType = mediaType;
    }
}
