package com.projectt48.T6.model;

import com.projectt48.T6.enums.enumAlertType;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Base64;

/**
 * One alert of the events channel: its kind, an identifier, the time it was made, its body and the signature that
 * identifies it. HiF signs with the key of the kind for the account that receives it (HMAC-SHA256 over kind, id, time
 * and body); the client checks the signature with the same key before acting, so a body is only ever read as the kind
 * it was signed for.
 *
 * @param type      the kind, which also says the level (strong or weak) and the model of the body
 * @param id        unique per alert, so that a client may ignore one it has already handled
 * @param at        when HiF made it, in milliseconds
 * @param body      the JSON of the body model of the kind, empty when the kind has none
 * @param signature Base64 (URL, no padding) of the HMAC-SHA256
 */
public record modelAlert(enumAlertType type, String id, long at, String body, String signature) implements Serializable {

    /** An alert signed with the key of its kind for one account. */
    public static modelAlert signed(String key, enumAlertType type, String id, long at, String body) {
        final String text = body != null ? body : "";
        return new modelAlert(type, id, at, text, signature(key, type, id, at, text));
    }

    /** True if the signature is the one this key gives; false without key, kind or signature. */
    public boolean verifiedWith(String key) {
        if (key == null || key.isEmpty() || type == null || signature == null) return false;
        final String expected = signature(key, type, id, at, body != null ? body : "");
        return MessageDigest.isEqual(expected.getBytes(StandardCharsets.UTF_8), signature.getBytes(StandardCharsets.UTF_8));
    }

    /** HMAC-SHA256 of {@code type \n id \n at \n body} under the key. */
    static String signature(String key, enumAlertType type, String id, long at, String body) {
        try {
            final Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            final String text = type.name() + "\n" + (id != null ? id : "") + "\n" + at + "\n" + body;
            return Base64.getUrlEncoder().withoutPadding().encodeToString(mac.doFinal(text.getBytes(StandardCharsets.UTF_8)));
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("HmacSHA256 unavailable", e);
        }
    }
}
