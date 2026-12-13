package com.projectt48.T6.model.format;

import java.io.Serializable;
import java.util.List;

/**
 * The wave of a voice note (HiF FORMATS.md), computed by T8 when it records.
 *
 * @param durationMs the duration of the sound
 * @param peaks      {@value #PEAKS} values from 0 to 100, the loudness along the sound
 */
public record modelVoiceWave(long durationMs, List<Integer> peaks) implements Serializable {

    public static final int PEAKS = 64;
}
