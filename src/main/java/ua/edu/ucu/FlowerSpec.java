package ua.edu.ucu;

public class FlowerSpec {
    private FlowerColor color;
    private FlowerType type;
    private Double sepalLength;

    public FlowerSpec(FlowerColor color, FlowerType type, Double sepalLength) {
        this.color = color;
        this.type = type;
        this.sepalLength = sepalLength;
    }

    public boolean matches(FlowerSpec actual) {
        if (color != null && color != actual.color) return false;
        if (type != null && type != actual.type) return false;
        if (sepalLength != null && !sepalLength.equals(actual.sepalLength)) return false;
        return true;
    }
}
