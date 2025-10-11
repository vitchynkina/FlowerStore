package ua.edu.ucu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.Random;

/**
 * Tests for {@link FlowerBucket}.
 */
public final class FlowerBucketTest {

    /** Random generator for test data. */
    private static final Random RANDOM_GENERATOR = new Random();
    /** Upper bound (exclusive) for random quantity. */
    private static final int MAX_QUANTITY = 1000;
    /** Upper bound (exclusive) for random price. */
    private static final int MAX_PRICE = 100;

    /** Bucket under test. */
    private FlowerBucket flowerBucket;

    /** Initializes a fresh {@link FlowerBucket} before each test. */
    @BeforeEach
    public void init() {
        flowerBucket = new FlowerBucket();
    }

    /** Price must equal sum of (price * quantity) for packs in the bucket. */
    @Test
    public void testPrice() {
        final int price = RANDOM_GENERATOR.nextInt(MAX_PRICE);
        final int quantity = RANDOM_GENERATOR.nextInt(MAX_QUANTITY);

        final Flower flower = new Flower();
        flower.setFlowerType(FlowerType.ROSE);
        flower.setPrice(price);

        final FlowerPack flowerPack = new FlowerPack(flower, quantity);
        flowerBucket.addFlowerPack(flowerPack);

        Assertions.assertEquals(price * quantity, flowerBucket.getPrice());
    }
}
