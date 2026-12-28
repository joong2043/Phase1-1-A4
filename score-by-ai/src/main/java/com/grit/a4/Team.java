package com.grit.a4;

public enum Team {
    HOME("홈팀"),
    AWAY("원정팀");

    private final String displayName;

    Team(String displayName) {
        this.displayName = displayName;
    }

    public String displayName() {
        return displayName;
    }
}
