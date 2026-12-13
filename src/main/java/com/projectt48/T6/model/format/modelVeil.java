package com.projectt48.T6.model.format;

import java.io.Serializable;

/**
 * A media hidden behind a warning the author chose (HiF FORMATS.md, owner 2026-12-13: three reasons and a free one);
 * the reader touches to see it.
 *
 * @param warning {@value #SPOILER}, {@value #SENSITIVE} or {@value #OTHER}
 * @param label   the author's words for {@value #OTHER}, {@value #MAX_LABEL} characters at most; empty otherwise
 */
public record modelVeil(String warning, String label) implements Serializable {

    public static final String SPOILER = "spoiler";
    public static final String SENSITIVE = "sensitive";
    public static final String OTHER = "other";
    public static final int MAX_LABEL = 60;
}
