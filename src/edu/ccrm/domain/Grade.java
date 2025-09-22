// FILE: src/edu/ccrm/domain/Grade.java
package edu.ccrm.domain;

/**
 * Another example of an Enum with constructors and methods.
 */
public enum Grade {
    S(10.0), A(9.0), B(8.0), C(7.0), D(6.0), E(5.0), F(0.0), NA(-1.0);

    private final double point;

    Grade(double point) {
        this.point = point;
    }

    public double getPoint() {
        return point;
    }
}
// END OF FILE: src/edu/ccrm/domain/Grade.java