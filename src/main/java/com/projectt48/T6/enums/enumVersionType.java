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
     * Retrouve la constante d'après son libellé ({@link #getValue()}), ou {@code null} si aucune ne
     * correspond. Remplace {@code valueOf(int)}, dont la table était indexée par libellé et ne
     * répondait donc jamais à un entier.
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
