package com.projectt48.T6.enums;

import java.util.Collection;
import java.util.EnumSet;
import java.util.regex.Pattern;

/**
 * The kinds of content the creator of a group can forbid in it, kind by kind, once and for all at its creation
 * (HiF APRES-TESTS.md §3). The circle rights still apply on top of it: the stricter of the two wins, so a group can
 * only restrict further.
 *
 * <p>The names travel as they are: in the {@code forbiddenContent} array of a group, and comma-separated in the
 * creation request ({@code insertGroup}).
 */
public enum enumGroupContent {
    text,
    image,
    video,
    sound,
    location,
    event,
    survey,
    link;

    /**
     * What counts as a link in a message: an address with a scheme ({@code https://…}, {@code ftp://…}) or one that
     * starts with {@code www.}. A bare domain ({@code example.org}) is not one: T8 does not make it clickable either.
     */
    private static final Pattern LINK = Pattern.compile("(?i)(?:\\b[a-z][a-z0-9+.-]*://\\S|\\bwww\\.\\S)");

    /** Does this text hold a link, as {@link #LINK} defines it? Both T8 and HiF decide with this rule. */
    public static boolean containsLink(String text) {
        return text != null && LINK.matcher(text).find();
    }

    /** The kind of this name, or {@code null} when there is none (a name from a newer version, a typo). */
    public static enumGroupContent of(String name) {
        if (name == null) return null;
        for (enumGroupContent kind : values()) {
            if (kind.name().equals(name.strip())) return kind;
        }
        return null;
    }

    /** The kinds as the creation request carries them: their names, comma-separated, in the order of this enum. */
    public static String join(Collection<enumGroupContent> kinds) {
        final StringBuilder text = new StringBuilder();
        if (kinds == null) return "";
        for (enumGroupContent kind : sorted(kinds)) {
            if (text.length() > 0) text.append(',');
            text.append(kind.name());
        }
        return text.toString();
    }

    /** The kinds without repeats or {@code null}s, in the order of this enum. */
    public static EnumSet<enumGroupContent> sorted(Collection<enumGroupContent> kinds) {
        final EnumSet<enumGroupContent> set = EnumSet.noneOf(enumGroupContent.class);
        if (kinds == null) return set;
        for (enumGroupContent kind : kinds) {
            if (kind != null) set.add(kind);
        }
        return set;
    }
}
