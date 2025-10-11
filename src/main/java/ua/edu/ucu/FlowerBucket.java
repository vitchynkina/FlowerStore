package ua.edu.ucu;

import java.util.ArrayList;
import java.util.List;

public class FlowerBucket {
    private List<FlowerPack> flowerPacks;

    public FlowerBucket() {
        this.flowerPacks = new ArrayList<>();
    }

    public void addFlowerPack(FlowerPack flowerPack) {
        flowerPacks.add(flowerPack);
    }

    public double getPrice() {
        return flowerPacks.stream()
            .mapToDouble(pack -> pack.getPrice())
            .sum();
    }

    public boolean contains(FlowerSpec spec) {
        return flowerPacks.stream()
            .anyMatch(pack -> pack.consists(spec));
    }
}
