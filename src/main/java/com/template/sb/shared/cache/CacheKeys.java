package com.template.sb.shared.cache;

public enum CacheKeys {
    CARS("cars");

    private final String value; 

    private CacheKeys(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
