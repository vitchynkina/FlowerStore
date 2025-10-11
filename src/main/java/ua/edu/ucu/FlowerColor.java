package ua.edu.ucu;

import lombok.Getter;

/**
 * Enumeration of available flower colors and their hex codes.
 */
@Getter
public enum FlowerColor {

    /** Red color (#FF0000). */
    RED("#FF0000"),
    /** Blue color (#0000FF). */
    BLUE("#0000FF"),
    /** Yellow color (#FFFF00). */
    YELLOW("#FFFF00"),
    /** White color (#FFFFFF). */
    WHITE("#FFFFFF");

    /** Hexadecimal color code (e.g. "#FF0000"). */
    private final String code;

    /**
     * Creates a {@code FlowerColor} enum constant with its hex code.
     *
     * @param colorCode the hexadecimal color code
     */
    FlowerColor(final String colorCode) {
        this.code = colorCode;
    }

    /**
     * Returns the hexadecimal color code of this flower color.
     *
     * @return hex color code
     */
    public String getCode() {
        return code;
    }
}
