package ua.edu.ucu;

/**
 * Represents the specification of a flower, including its color,
 * type and sepal length.
 * <p>
 * Used for comparing and matching flowers by attributes.
 * </p>
 */
public final class FlowerSpec {

    /** The color of the flower. */
    private FlowerColor color;
    /** The type of the flower. */
    private FlowerType type;
    /** The sepal length of the flower. */
    private Double sepalLength;

    /**
     * Creates a new {@code FlowerSpec} with given attributes.
     *
     * @param inputColor       the color of the flower
     * @param inputType        the type of the flower
     * @param inputSepalLength the sepal length of the flower
     */
    public FlowerSpec(final FlowerColor inputColor,
                      final FlowerType inputType,
                      final Double inputSepalLength) {
        this.color = inputColor;
        this.type = inputType;
        this.sepalLength = inputSepalLength;
    }

    /**
     * Checks whether the current spec matches another flower spec.
     *
     * @param actual the flower spec to compare with
     * @return {@code true} if all non-null attributes match,
     *         {@code false} otherwise
     */
    public boolean matches(final FlowerSpec actual) {
        if (color != null && color != actual.color) {
            return false;
        }
        if (type != null && type != actual.type) {
            return false;
        }
        if (sepalLength != null
                && !sepalLength.equals(actual.sepalLength)) {
            return false;
        }
        return true;
    }
}
