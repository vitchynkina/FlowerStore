/**
 * Represents a flower with color, type, sepal length and price.
 * Provides access to its specification through {@link FlowerSpec}.
 */
package ua.edu.ucu;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * The {@code Flower} class models a single flower in the store.
 * Each flower has color, sepal length, price and type.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class Flower {

    /** The color of the flower. */
    private FlowerColor color;
    /** The length of the sepal (in cm). */
    private double sepalLength;
    /** The price of the flower. */
    private double price;
    /** The flower type (e.g., ROSE, TULIP, CHAMOMILE). */
    private FlowerType flowerType;

    /**
     * Creates a new flower as a copy of another flower.
     *
     * @param other the flower to copy
     */
    public Flower(final Flower other) {
        this.color = other.color;
        this.flowerType = other.flowerType;
        this.sepalLength = other.sepalLength;
        this.price = other.price;
    }

    /**
     * Returns the color code of the flower (e.g., "#FF0000" for red).
     *
     * @return color code as a {@link String}
     */
    public String getColor() {
        return color.getCode();
    }

    /**
     * Returns the specification of the flower.
     *
     * @return a {@link FlowerSpec} containing color, type and sepal length
     */
    public FlowerSpec getSpec() {
        return new FlowerSpec(color, flowerType, sepalLength);
    }
}
