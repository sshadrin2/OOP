package ru.nsu.sshadrin2.marklist;

public enum Grade {
    EXCELLENT(5),
    GOOD(4),
    SATISFACTORY(3),
    FAIL(2),
    PASS(-1),
    NOT_PASSED(-1);

    private final int numericValue;

    Grade(int numericValue) {
        this.numericValue = numericValue;
    }

    /**
     * Gets numeric value of a grade.
     *
     * @return value of a grade
     */
    public int getNumericValue() {
        return numericValue;
    }

    /**
     * Checks if a grade is representable with a numeric value.
     *
     * @return true if a grade is representable with a numeric value
     */
    public boolean isNumeric()    {
        return numericValue > 0;
    }
}
