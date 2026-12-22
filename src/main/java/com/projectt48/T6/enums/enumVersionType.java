package com.projectt48.T6.enums;

public enum enumVersionType {

    release("Release "),
    beta("Beta"),

    alpha("Alpha"),

    RC("Release candidate");

    private final String value;

    enumVersionType(String i) {
        this.value = i;
    }

    /**
     * Finds the constant from its label ({@link #getValue()}), or {@code null} if none matches. Replaces {@code
     * valueOf(int)}, whose table was indexed by label and therefore never answered an integer.
     */
    public static enumVersionType fromValue(String value) {
        for (enumVersionType type : values()) {
            if (type.value.equals(value)) return type;
        }
        return null;
    }

    public String getValue() {
        return value;
    }
}
