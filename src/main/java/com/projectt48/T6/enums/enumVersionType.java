package com.projectt48.T6.enums;

import java.util.HashMap;

public enum enumVersionType {

    release("Release "),
    beta("Beta"),

    alpha("Alpha"),

    RC("Release candidate");

    private static final HashMap<Object, Object> map = new HashMap<>();

    static {
        for (enumVersionType length : enumVersionType.values()) {
            map.put(length.value, length);
        }
    }

    private final String value;

    enumVersionType(String i) {
        this.value = i;
    }

    public static enumVersionType valueOf(int pageType) {
        return (enumVersionType) map.get(pageType);
    }

    public String getValue() {
        return value;
    }
}
