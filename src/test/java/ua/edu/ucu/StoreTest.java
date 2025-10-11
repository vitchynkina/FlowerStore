package ua.edu.ucu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.List;
import java.util.Random;

/**
 * Tests for {@link Store}.
 */
public final class StoreTest {

    /** Random generator for test data. */
    private static final Random RANDOM = new Random();
    /** Upper bound (exclusive) for random price. */
    private static final int MAX_PRICE = 100;
    /** Upper bound (exclusive) for random quantity. */
    private static final int MAX_QUANTITY = 10;

    /** Sepal length used for ROSE matching. */
    private static final double SEPAL_ROSE = 10.0;
    /** Sepal length used for TULIP examples. */
    private static final double SEPAL_TULIP = 8.0;

    /** Store under test. */
    private Store store;

    /** Initializes a fresh {@link Store} before each test. */
    @BeforeEach
    public void init() {
        store = new Store();
    }

    /** Store.search should find a bucket that matches the given spec. */
    @Test
    public void testSearchFindsMatchingBucket() {
        // Rose, RED, sepal = 10.0
        final Flower rose = new Flower();
        rose.setFlowerType(FlowerType.ROSE);
        rose.setColor(FlowerColor.RED);
        rose.setSepalLength(SEPAL_ROSE);
        rose.setPrice(RANDOM.nextInt(MAX_PRICE) + 1);

        final FlowerBucket bucket1 = new FlowerBucket();
        bucket1.addFlowerPack(
            new FlowerPack(rose, RANDOM.nextInt(MAX_QUANTITY) + 1)
        );

        // Tulip, YELLOW, sepal = 8.0
        final Flower tulip = new Flower();
        tulip.setFlowerType(FlowerType.TULIP);
        tulip.setColor(FlowerColor.YELLOW);
        tulip.setSepalLength(SEPAL_TULIP);
        tulip.setPrice(RANDOM.nextInt(MAX_PRICE) + 1);

        final FlowerBucket bucket2 = new FlowerBucket();
        bucket2.addFlowerPack(
            new FlowerPack(tulip, RANDOM.nextInt(MAX_QUANTITY) + 1)
        );

        store.addBucket(bucket1);
        store.addBucket(bucket2);

        final FlowerSpec search =
            new FlowerSpec(FlowerColor.RED, FlowerType.ROSE, SEPAL_ROSE);
        final List<FlowerBucket> result = store.search(search);

        Assertions.assertEquals(1, result.size());
        Assertions.assertTrue(result.contains(bucket1));
    }

    /** Store.search should return empty list when no bucket matches. */
    @Test
    public void testSearchReturnsEmptyWhenNoMatch() {
        final Flower f = new Flower();
        f.setFlowerType(FlowerType.TULIP);
        f.setColor(FlowerColor.YELLOW);
        f.setSepalLength(SEPAL_TULIP);
        f.setPrice(RANDOM.nextInt(MAX_PRICE) + 1);

        final FlowerBucket bucket = new FlowerBucket();
        bucket.addFlowerPack(
            new FlowerPack(f, RANDOM.nextInt(MAX_QUANTITY) + 1)
        );
        store.addBucket(bucket);

        final FlowerSpec search =
            new FlowerSpec(FlowerColor.WHITE, FlowerType.ROSE, SEPAL_ROSE);
        final List<FlowerBucket> result = store.search(search);

        Assertions.assertTrue(result.isEmpty());
    }

    /** Store.search on empty inventory should return empty list. */
    @Test
    public void testSearchOnEmptyInventory() {
        final FlowerSpec search = new FlowerSpec(null, null, null);
        final List<FlowerBucket> result = store.search(search);
        Assertions.assertTrue(result.isEmpty());
    }
}
