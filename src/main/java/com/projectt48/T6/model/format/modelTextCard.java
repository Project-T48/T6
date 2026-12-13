package com.projectt48.T6.model.format;

import java.io.Serializable;

/**
 * A text card (HiF FORMATS.md): a short text in large letters; its colours come from the author's ambiance.
 *
 * @param text  the text, {@value #MAX_TEXT} characters at most
 * @param style the name of a card style T8 knows ({@value #PLAIN} when it does not know it)
 * @param align {@value #CENTER}, {@value #START}
 */
public record modelTextCard(String text, String style, String align) implements Serializable {

    public static final int MAX_TEXT = 280;
    public static final String PLAIN = "plain";
    public static final String CENTER = "center";
    public static final String START = "start";
}
