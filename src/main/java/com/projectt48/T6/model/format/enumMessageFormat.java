package com.projectt48.T6.model.format;

import com.projectt48.T6.enums.enumRefMedia;

import java.util.List;

/**
 * The form of a simple content of a group or of a conversation between two accounts (HiF FORMATS.md, owner
 * 2026-12-13: « des déclinaisons des contenus média »): what its media are for and how the reader sees them. Not in the
 * ephemeral groups. A message without format is {@link #classic}.
 */
public enum enumMessageFormat {

    /** As before: a text, media, a carousel when there are several. */
    classic(List.of(), 0, Integer.MAX_VALUE),
    /** A short text in large letters on the author's ambiance; no media. */
    textCard(List.of(), 0, 0),
    /** Two photos, before then after, with a slider between them. */
    beforeAfter(List.of("imageMedia"), 2, 2),
    /** One photo the author drew or wrote on before sending (flattened by T8). */
    annotated(List.of("imageMedia"), 1, 1),
    /** One sound recorded in T8, with its wave and its duration. */
    voiceNote(List.of("sonMedia"), 1, 1),
    /**
     * Photos, then one sound played over them. As many photos as the author's circle lets a message carry (its number
     * of media, the sound included): the circle's rule, never one of the format (owner, 2026-12-14).
     */
    soundSlideshow(List.of("imageMedia", "sonMedia"), 2, Integer.MAX_VALUE),
    /** 3 to 6 seconds of video without sound, looping in the bubble. */
    shortLoop(List.of("videoMedia"), 1, 1);

    private final List<String> rewards;
    private final int fewestMedia;
    private final int mostMedia;

    enumMessageFormat(List<String> rewards, int fewestMedia, int mostMedia) {
        this.rewards = rewards;
        this.fewestMedia = fewestMedia;
        this.mostMedia = mostMedia;
    }

    /** The rights of the circle this format asks (names of the circle rewards, as HiF names them). */
    public List<String> rewards() {
        return rewards;
    }

    /**
     * Are these media, in their order, what this format carries? Before then after; photos then one sound for the
     * slideshow. A classic message takes anything (each media keeps its own reward).
     */
    public boolean carries(List<enumRefMedia> media) {
        if (media.size() < fewestMedia || media.size() > mostMedia) return false;
        return switch (this) {
            case classic -> true;
            case textCard -> media.isEmpty();
            case beforeAfter, annotated -> media.stream().allMatch(type -> type == enumRefMedia.simpleImage);
            case voiceNote -> media.get(0) == enumRefMedia.simpleSound;
            case shortLoop -> media.get(0) == enumRefMedia.simpleVideo;
            case soundSlideshow -> media.get(media.size() - 1) == enumRefMedia.simpleSound
                    && media.subList(0, media.size() - 1).stream().allMatch(type -> type == enumRefMedia.simpleImage);
        };
    }
}
