package com.softwaretesting.domain;

/**
 * Типы активностей персонажей
 */
public enum ActivityType {
    DRINKING("пьет"),
    READING("читает"),
    DISCUSSING("обсуждает"),
    RESTING("отдыхает"),
    REALIZING("рассудил"),
    PILOTING("управляет кораблем");

    private final String displayName;

    ActivityType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
