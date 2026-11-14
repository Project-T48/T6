package com.projectt48.T6.model;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;

/**
 * The presence code of an event (HiF APRES-TESTS.md §1, owner's answers of 2026-11-14): the author's phone shows a QR
 * code that changes every 10 seconds, computed from a secret HiF gave it; a participant scans it and sends it with
 * their precise position. Shared by HiF, which checks it, and T8, which shows it: both compute it here.
 *
 * <p>The code is a time-based one-time password in the manner of RFC 6238: HMAC-SHA256 of the step number with the
 * secret, truncated to six digits. The QR carries the event, the step and the code ({@link #payload}): the step tells
 * HiF which code it checks, and HiF accepts only the steps close to its own clock.
 *
 * @param idEvent the event
 * @param step    the step the code was computed for
 * @param code    the six digits
 */
public record modelEventPresence(String idEvent, long step, String code) {

    /** A code lasts this long. */
    public static final long STEP_MS = 10_000L;
    /** What a QR of HiF's events starts with. */
    public static final String PREFIX = "hifevent:";
    static final int DIGITS = 6;

    /** The step of an instant. */
    public static long step(long now) {
        return Math.floorDiv(now, STEP_MS);
    }

    /** The code of a step, from the secret (hexadecimal) of the event; empty for a secret that is not one. */
    public static String code(String secretHex, long step) {
        final byte[] secret = hex(secretHex);
        if (secret == null || secret.length == 0) return "";
        try {
            final Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret, "HmacSHA256"));
            final byte[] hash = mac.doFinal(ByteBuffer.allocate(Long.BYTES).putLong(step).array());
            // dynamic truncation, RFC 4226 §5.3
            final int offset = hash[hash.length - 1] & 0x0f;
            final int binary = ((hash[offset] & 0x7f) << 24) | ((hash[offset + 1] & 0xff) << 16)
                    | ((hash[offset + 2] & 0xff) << 8) | (hash[offset + 3] & 0xff);
            // not String.format: some locales write other digits
            final StringBuilder digits = new StringBuilder(Integer.toString(binary % 1_000_000));
            while (digits.length() < DIGITS) digits.insert(0, '0');
            return digits.toString();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("HmacSHA256 unavailable", e);
        }
    }

    /** The bytes of a hexadecimal string; {@code null} when it is not one (HexFormat is missing on older Androids). */
    static byte[] hex(String text) {
        if (text == null || text.length() % 2 != 0) return null;
        final byte[] bytes = new byte[text.length() / 2];
        for (int i = 0; i < bytes.length; i++) {
            final int high = Character.digit(text.charAt(2 * i), 16);
            final int low = Character.digit(text.charAt(2 * i + 1), 16);
            if (high < 0 || low < 0) return null;
            bytes[i] = (byte) ((high << 4) | low);
        }
        return bytes;
    }

    /** What the author's QR shows at this instant. */
    public static String payload(String idEvent, String secretHex, long now) {
        final long step = step(now);
        return PREFIX + idEvent + ':' + step + ':' + code(secretHex, step);
    }

    /** What a scanned QR says; {@code null} when it is not the code of an event. */
    public static modelEventPresence parse(String payload) {
        if (payload == null || !payload.startsWith(PREFIX)) return null;
        final String[] parts = payload.substring(PREFIX.length()).split(":", -1);
        if (parts.length != 3 || parts[0].isEmpty() || parts[2].length() != DIGITS) return null;
        try {
            final long step = Long.parseLong(parts[1]);
            for (int i = 0; i < DIGITS; i++) {
                final char c = parts[2].charAt(i);
                if (c < '0' || c > '9') return null;
            }
            return new modelEventPresence(parts[0], step, parts[2]);
        } catch (NumberFormatException notAStep) {
            return null;
        }
    }

    /** Is this the code of its step for that secret? Compared in constant time. */
    public boolean matches(String secretHex) {
        final String expected = code(secretHex, step);
        return !expected.isEmpty() && MessageDigest.isEqual(expected.getBytes(StandardCharsets.US_ASCII),
                code.getBytes(StandardCharsets.US_ASCII));
    }
}
