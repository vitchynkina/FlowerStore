/**
 * Store
 */

package ua.edu.ucu;

import java.util.ArrayList;
import java.util.List;

public final class Store {
    private List<FlowerBucket> buckets = new ArrayList<>();

    public void addBucket(FlowerBucket bucket) {
        buckets.add(bucket);
    }

    public List<FlowerBucket> search(FlowerSpec spec) {
        List<FlowerBucket> suitable_buckets = new ArrayList<>();
        for (FlowerBucket bucket : buckets) {
            if (bucket.contains(spec)) {
                suitable_buckets.add(bucket);
            }
        }
        return suitable_buckets;
    }
}
