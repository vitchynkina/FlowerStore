package ua.edu.ucu;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Random;

/**
 * Tests for {@link FlowerSpec}.
 */
public final class FlowerSpecTest {

    /** Random generator for test data. */
    private static final Random random = new Random();
    /** Upper bound (exclusive) for random sepal length. */
    private static final int maxSepal = 50;

    /** Example sepal length for matchesAnything() case 1. */
    private static final double exSepal1 = 10.0;
    /** Example sepal length for matchesAnything() case 2. */
    private static final double exSepal2 = 7.0;
    /** Offset used to ensure search and actual sepal differ. */
    private static final int sepalsOffset = 10;
    /** Delta to shift actual sepal away from search. */
    private static final double sepalsDelta = 1.0;

    /** Exact match by all fields should return true. */
    @Test
    public void matchesExactMatch() {
        final double sepal = (double) (random.nextInt(maxSepal) + 1);
        final FlowerSpec search =
            new FlowerSpec(FlowerColor.RED, FlowerType.ROSE, sepal);
        final FlowerSpec actual =
            new FlowerSpec(FlowerColor.RED, FlowerType.ROSE, sepal);

        Assertions.assertTrue(search.matches(actual));
    }

    /** Match by color only should return true. */
    @Test
    public void matchesColor() {
        final double sepalActual = (double) (random.nextInt(maxSepal) + 1);
        final FlowerSpec search =
            new FlowerSpec(FlowerColor.YELLOW, null, null);
        final FlowerSpec actual =
            new FlowerSpec(FlowerColor.YELLOW, FlowerType.TULIP, sepalActual);

        Assertions.assertTrue(search.matches(actual));
    }

    /** Match by type only should return true. */
    @Test
    public void matchesType() {
        final double sepalActual = (double) (random.nextInt(maxSepal) + 1);
        final FlowerSpec search =
            new FlowerSpec(null, FlowerType.CHAMOMILE, null);
        final FlowerSpec actual =
            new FlowerSpec(
                FlowerColor.WHITE,
                FlowerType.CHAMOMILE,
                sepalActual
            );

        Assertions.assertTrue(search.matches(actual));
    }

    /** Match by sepal length only should return true. */
    @Test
    public void matchesSepal() {
        final double sepal = (double) (random.nextInt(maxSepal) + 1);
        final FlowerSpec search = new FlowerSpec(null, null, sepal);
        final FlowerSpec actual =
            new FlowerSpec(FlowerColor.BLUE, FlowerType.ROSE, sepal);

        Assertions.assertTrue(search.matches(actual));
    }

    /** Null search spec (anything) should match any actual spec. */
    @Test
    public void matchesAnything() {
        final FlowerSpec search =
            new FlowerSpec(null, null, null);
        final FlowerSpec actual1 =
            new FlowerSpec(FlowerColor.RED, FlowerType.ROSE, exSepal1);
        final FlowerSpec actual2 =
            new FlowerSpec(FlowerColor.WHITE, FlowerType.TULIP, exSepal2);

        Assertions.assertTrue(search.matches(actual1));
        Assertions.assertTrue(search.matches(actual2));
    }

    /** Different color should not match. */
    @Test
    public void notMatchColorDiffers() {
        final double sepal = (double) (random.nextInt(maxSepal) + 1);
        final FlowerSpec search =
            new FlowerSpec(FlowerColor.RED, FlowerType.ROSE, sepal);
        final FlowerSpec actual =
            new FlowerSpec(FlowerColor.WHITE, FlowerType.ROSE, sepal);

        Assertions.assertFalse(search.matches(actual));
    }

    /** Different type should not match. */
    @Test
    public void notMatchTypeDiffers() {
        final double sepal = (double) (random.nextInt(maxSepal) + 1);
        final FlowerSpec search =
            new FlowerSpec(FlowerColor.YELLOW, FlowerType.TULIP, sepal);
        final FlowerSpec actual =
            new FlowerSpec(FlowerColor.YELLOW, FlowerType.ROSE, sepal);

        Assertions.assertFalse(search.matches(actual));
    }

    /** Different sepal length should not match. */
    @Test
    public void notMatchSepalLengthDiffers() {
        final double sepalSearch =
            (double) (random.nextInt(maxSepal) + sepalsOffset);
        final double sepalActual = sepalSearch + sepalsDelta;

        final FlowerSpec search =
            new FlowerSpec(FlowerColor.BLUE, FlowerType.TULIP, sepalSearch);
        final FlowerSpec actual =
            new FlowerSpec(FlowerColor.BLUE, FlowerType.TULIP, sepalActual);

        Assertions.assertFalse(search.matches(actual));
    }
}
