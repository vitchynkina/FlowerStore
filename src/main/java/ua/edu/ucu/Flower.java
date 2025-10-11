/**
 * Flower
 */
package ua.edu.ucu;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Flower {

    private FlowerColor color;
    private double sepalLength;
    private double price;
    private FlowerType flowerType;

    public Flower(Flower other) {
        this.color = other.color;
        this.flowerType = other.flowerType;
        this.sepalLength = other.sepalLength;
        this.price = other.price;
    }

    public String getColor() {
        return color.getCode();
    }

    public FlowerSpec getSpec() {
        return new FlowerSpec(color, flowerType, sepalLength);
    }
}
