package edu.ccrm.domain;

/**
 * Demonstrates an Enum with a constructor and fields.
 */
public enum Semester {
    SPRING("Spring"),
    SUMMER("Summer"),
    FALL("Fall"),
    WINTER("Winter");

    private final String displayName;

    Semester(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
// END OF FILE: src/edu/ccrm/domain/Semester.java

