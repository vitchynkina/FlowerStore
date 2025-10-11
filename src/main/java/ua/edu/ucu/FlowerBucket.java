package ua.edu.ucu;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a bucket that contains multiple {@link FlowerPack}s.
 * Provides methods for adding packs, calculating total price,
 * and checking if it contains flowers matching a given spec.
 */
public final class FlowerBucket {

    /** List of flower packs contained in this bucket. */
    private final List<FlowerPack> flowerPacks;

    /** Creates an empty flower bucket. */
    public FlowerBucket() {
        this.flowerPacks = new ArrayList<>();
    }

    /**
     * Adds a flower pack to this bucket.
     *
     * @param flowerPack the pack to add (must not be null)
     */
    public void addFlowerPack(final FlowerPack flowerPack) {
        flowerPacks.add(flowerPack);
    }

    /**
     * Calculates the total price of all flower packs in this bucket.
     *
     * @return total price of all flower packs
     */
    public double getPrice() {
        return flowerPacks.stream()
            .mapToDouble(FlowerPack::getPrice)
            .sum();
    }

    /**
     * Checks if the bucket contains at least one flower pack
     * that consists of flowers matching the provided spec.
     *
     * @param spec the flower specification to check
     * @return {@code true} if there is at least one matching pack,
     *         otherwise {@code false}
     */
    public boolean contains(final FlowerSpec spec) {
        return flowerPacks.stream()
            .anyMatch(pack -> pack.consists(spec));
    }
}
