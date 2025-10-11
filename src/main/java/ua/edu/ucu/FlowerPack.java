package ua.edu.ucu;

import lombok.Data;

/**
 * A pack of identical flowers with a specific quantity.
 */
@Data
public final class FlowerPack {

    /** Flower instance contained in this pack. */
    private Flower flower;

    /** Number of flowers in the pack. */
    private int quantity;

    /**
     * Creates a new flower pack.
     *
     * @param srcFlower the flower to copy into the pack (must not be null)
     * @param qty       number of stems in the pack
     */
    public FlowerPack(final Flower srcFlower, final int qty) {
        this.flower = new Flower(srcFlower);
        this.quantity = qty;
    }

    /**
     * Calculates the total price of this pack.
     *
     * @return price of a single flower multiplied by quantity
     */
    public double getPrice() {
        return flower.getPrice() * quantity;
    }

    /**
     * Checks whether this pack consists of flowers matching the given spec.
     *
     * @param spec the specification to match against
     * @return {@code true} if the pack matches, otherwise {@code false}
     */
    public boolean consists(final FlowerSpec spec) {
        final FlowerSpec actualSpec = this.getFlower().getSpec();
        return spec.matches(actualSpec);
    }
}
