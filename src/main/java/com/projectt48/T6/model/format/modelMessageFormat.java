package com.projectt48.T6.model.format;

import org.jspecify.annotations.Nullable;

import java.io.Serializable;

/**
 * The form of a message of a group or of a conversation (HiF FORMATS.md): one model for HiF, T7 and T8. Absent from a
 * message: {@link enumMessageFormat#classic}.
 *
 * @param format   what the message is
 * @param card     the card of {@link enumMessageFormat#textCard}
 * @param wave     the wave of {@link enumMessageFormat#voiceNote}
 * @param veil     the media hidden behind a warning; {@code null}: shown
 * @param viewOnce each reader opens the media once, then HiF no longer serves it to them (its author always sees it)
 * @param version  {@value #VERSION}: a later form an older T8 does not know is shown as classic
 */
public record modelMessageFormat(enumMessageFormat format, @Nullable modelTextCard card, @Nullable modelVoiceWave wave,
                                 @Nullable modelVeil veil, boolean viewOnce, int version) implements Serializable {

    public static final int VERSION = 1;

    /** A message of this format, shown, without card nor wave. */
    public static modelMessageFormat of(enumMessageFormat format) {
        return new modelMessageFormat(format, null, null, null, false, VERSION);
    }
}
