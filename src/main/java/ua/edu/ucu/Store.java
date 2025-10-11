package ua.edu.ucu;

import java.util.ArrayList;
import java.util.List;

/**
 * Store of flower buckets. Provides API to add buckets
 * and search for buckets that match a given {@link FlowerSpec}.
 * <p>Class is final as it is not intended for inheritance.</p>
 */
public final class Store {

    /** Internal storage for all buckets available in the store. */
    private final List<FlowerBucket> buckets = new ArrayList<>();

    /**
     * Adds a bucket to the store.
     *
     * @param bucket the bucket to add (must not be null)
     */
    public void addBucket(final FlowerBucket bucket) {
        buckets.add(bucket);
    }

    /**
     * Finds all buckets that contain at least one flower matching the given spec.
     *
     * @param spec the flower specification to search for
     * @return list of buckets that satisfy the specification (may be empty)
     */
    public List<FlowerBucket> search(final FlowerSpec spec) {
        final List<FlowerBucket> suitableBuckets = new ArrayList<>();
        for (final FlowerBucket bucket : buckets) {
            if (bucket.contains(spec)) {
                suitableBuckets.add(bucket);
            }
        }
        return suitableBuckets;
    }
}
