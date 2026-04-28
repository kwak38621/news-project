package com.news.domain;

public enum Category {
    POLITICS("정치"),
    ECONOMY("경제"),
    SOCIETY("사회"),
    IT("IT"),
    SPORTS("스포츠"),
    WORLD("세계");

    private final String displayName;

    Category(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
