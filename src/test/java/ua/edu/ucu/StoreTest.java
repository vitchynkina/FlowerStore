package ua.edu.ucu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.List;
import java.util.Random;

public class StoreTest {
    private static Random RANDOM = new Random();
    private static int MAX_PRICE = 100;
    private static int MAX_QUANTITY = 10;
    private Store store;

    @BeforeEach
    public void init() {
        store = new Store();
    }

    @Test
    public void testSearchFindsMatchingBucket() {
        Flower r = new Flower();
        r.setFlowerType(FlowerType.ROSE);
        r.setColor(FlowerColor.RED);
        r.setSepalLength(10.0);
        r.setPrice(RANDOM.nextInt(MAX_PRICE) + 1);
        FlowerBucket b1 = new FlowerBucket();
        b1.addFlowerPack(new FlowerPack(r, RANDOM.nextInt(MAX_QUANTITY) + 1));

        Flower t = new Flower();
        t.setFlowerType(FlowerType.TULIP);
        t.setColor(FlowerColor.YELLOW);
        t.setSepalLength(8.0);
        t.setPrice(RANDOM.nextInt(MAX_PRICE) + 1);
        FlowerBucket b2 = new FlowerBucket();
        b2.addFlowerPack(new FlowerPack(t, RANDOM.nextInt(MAX_QUANTITY) + 1));

        store.addBucket(b1);
        store.addBucket(b2);

        FlowerSpec search = new FlowerSpec(FlowerColor.RED, FlowerType.ROSE, 10.0);
        List<FlowerBucket> result = store.search(search);

        Assertions.assertEquals(1, result.size());
        Assertions.assertTrue(result.contains(b1));
    }

    @Test
    public void testSearchReturnsEmptyWhenNoMatch() {
        Flower f = new Flower();
        f.setFlowerType(FlowerType.TULIP);
        f.setColor(FlowerColor.YELLOW);
        f.setSepalLength(8.0);
        f.setPrice(RANDOM.nextInt(MAX_PRICE) + 1);

        FlowerBucket bucket = new FlowerBucket();
        bucket.addFlowerPack(new FlowerPack(f, RANDOM.nextInt(MAX_QUANTITY) + 1));
        store.addBucket(bucket);

        FlowerSpec search = new FlowerSpec(FlowerColor.WHITE, FlowerType.ROSE, 10.0);
        List<FlowerBucket> result = store.search(search);

        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void testSearchOnEmptyInventory() {
        FlowerSpec search = new FlowerSpec(null, null, null);
        List<FlowerBucket> result = store.search(search);
        Assertions.assertTrue(result.isEmpty());
    }
}
