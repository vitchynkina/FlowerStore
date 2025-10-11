package ua.edu.ucu;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.Random;

public class FlowerSpecTest {
    private static Random RANDOM = new Random();
    private static int MAX_SEPAL = 50;

    @Test
    public void matchesExactMatch() {
        Double sepal = (double) (RANDOM.nextInt(MAX_SEPAL) + 1);
        FlowerSpec search =
            new FlowerSpec(FlowerColor.RED, FlowerType.ROSE, sepal);
        FlowerSpec actual =
            new FlowerSpec(FlowerColor.RED, FlowerType.ROSE, sepal);

        Assertions.assertTrue(search.matches(actual));
    }

    @Test
    public void matchesColor() {
        Double sepalActual = (double) (RANDOM.nextInt(MAX_SEPAL) + 1);
        FlowerSpec search =
            new FlowerSpec(FlowerColor.YELLOW, null, null);
        FlowerSpec actual =
            new FlowerSpec(FlowerColor.YELLOW, FlowerType.TULIP, sepalActual);

        Assertions.assertTrue(search.matches(actual));
    }

    @Test
    public void matchesType() {
        Double sepalActual = (double) (RANDOM.nextInt(MAX_SEPAL) + 1);
        FlowerSpec search =
            new FlowerSpec(null, FlowerType.CHAMOMILE, null);
        FlowerSpec actual =
            new FlowerSpec(
                FlowerColor.WHITE,
                FlowerType.CHAMOMILE,
                sepalActual
            );

        Assertions.assertTrue(search.matches(actual));
    }

    @Test
    public void matchesSepal() {
        Double sepal = (double) (RANDOM.nextInt(MAX_SEPAL) + 1);
        FlowerSpec search = new FlowerSpec(null, null, sepal);
        FlowerSpec actual =
            new FlowerSpec(FlowerColor.BLUE, FlowerType.ROSE, sepal);

        Assertions.assertTrue(search.matches(actual));
    }

    @Test
    public void matchesAnything() {
        FlowerSpec search =
            new FlowerSpec(null, null, null);
        FlowerSpec actual1 =
            new FlowerSpec(FlowerColor.RED, FlowerType.ROSE, 10.0);
        FlowerSpec actual2 =
            new FlowerSpec(FlowerColor.WHITE, FlowerType.TULIP, 7.0);

        Assertions.assertTrue(search.matches(actual1));
        Assertions.assertTrue(search.matches(actual2));
    }

    @Test
    public void notMatchColorDiffers() {
        Double sepal = (double) (RANDOM.nextInt(MAX_SEPAL) + 1);
        FlowerSpec search =
            new FlowerSpec(FlowerColor.RED, FlowerType.ROSE, sepal);
        FlowerSpec actual =
            new FlowerSpec(FlowerColor.WHITE, FlowerType.ROSE, sepal);

        Assertions.assertFalse(search.matches(actual));
    }

    @Test
    public void notMatchtypeDiffers() {
        Double sepal = (double) (RANDOM.nextInt(MAX_SEPAL) + 1);
        FlowerSpec search =
            new FlowerSpec(FlowerColor.YELLOW, FlowerType.TULIP, sepal);
        FlowerSpec actual =
            new FlowerSpec(FlowerColor.YELLOW, FlowerType.ROSE, sepal);

        Assertions.assertFalse(search.matches(actual));
    }

    @Test
    public void notMatchSepalLengthDiffers() {
        Double sepalSearch = (double) (RANDOM.nextInt(MAX_SEPAL) + 10);
        Double sepalActual = sepalSearch + 1.0;
        FlowerSpec search =
            new FlowerSpec(FlowerColor.BLUE, FlowerType.TULIP, sepalSearch);
        FlowerSpec actual =
            new FlowerSpec(FlowerColor.BLUE, FlowerType.TULIP, sepalActual);

        Assertions.assertFalse(search.matches(actual));
    }
}
