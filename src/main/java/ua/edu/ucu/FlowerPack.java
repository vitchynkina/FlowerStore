package ua.edu.ucu;

import lombok.Data;

@Data
public class FlowerPack {
    private Flower flower;
    private int quantity;

    public FlowerPack(Flower flower, int quantity) {
        this.flower = new Flower(flower);
        this.quantity = quantity;
    }

    public double getPrice() {
        return flower.getPrice() * quantity;
    }

    public boolean consists(FlowerSpec spec) {
        FlowerSpec actualSpec = this.getFlower().getSpec();
        return spec.matches(actualSpec);
    }
}
