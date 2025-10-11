package ua.edu.ucu;

public class Main {
    public static void main(String[] args) {
        Flower flower = new Flower(FlowerColor.RED, 10, 70, FlowerType.ROSE);

        FlowerPack flowerPack = new FlowerPack(flower, 11);


        FlowerBucket flowerBucket = new FlowerBucket();
        flowerBucket.addFlowerPack(flowerPack);

        System.out.println(flowerBucket.getPrice());

        flower.setPrice(100);
        System.out.println(flowerBucket.getPrice());
    }
}