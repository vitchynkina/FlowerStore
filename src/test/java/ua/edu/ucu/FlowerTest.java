package ua.edu.ucu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.Random;

/**
 * Tests for {@link Flower}.
 */
public final class FlowerTest {

    /** Random generator for test data. */
    private static final Random RANDOM_GENERATOR = new Random();
    /** Upper bound (exclusive) for random price. */
    private static final int MAX_PRICE = 100;

    /** Flower instance under test. */
    private Flower flower;

    /** Initializes a fresh {@link Flower} before each test. */
    @BeforeEach
    public void init() {
        flower = new Flower();
    }

    /** Price getter should return the value previously set. */
    @Test
    public void testPrice() {
        final int price = RANDOM_GENERATOR.nextInt(MAX_PRICE);
        flower.setPrice(price);
        Assertions.assertEquals(price, flower.getPrice());
    }

    /** Color getter should return hex code for the set color. */
    @Test
    public void testColor() {
        final FlowerColor color = FlowerColor.RED;
        flower.setColor(color);
        Assertions.assertEquals("#FF0000", flower.getColor());
    }
}
