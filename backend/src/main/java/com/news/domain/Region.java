package com.news.domain;

public enum Region {
    DOMESTIC("국내"),
    INTERNATIONAL("해외");

    private final String displayName;

    Region(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
