package io.github.BushyMustache.centroidFinder;

import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import org.junit.jupiter.api.Test;

class DistanceImageColorReplacerTest {

    private final ColorDistanceFinder distanceFinder =
        new EuclideanColorDistance();

    private static final int RED = 0xFF0000;
    private static final int GREEN = 0x00FF00;
    private static final int BLUE = 0x0000FF;
    private static final int WHITE = 0xFFFFFF;
    private static final int BLACK = 0x000000;

    // Extract the standard six-digit RGB color.
    private int getColor(BufferedImage image, int x, int y) {
        return image.getRGB(x, y) & 0xFFFFFF;
    }

    @Test
    void testExactColorReplacement() {
        BufferedImage image = new BufferedImage(
            1, 1, BufferedImage.TYPE_INT_RGB
        );

        image.setRGB(0, 0, RED);

        ImageColorReplacer replacer =
            new DistanceImageColorReplacer(
                distanceFinder, RED, GREEN, 0
            );

        BufferedImage result = replacer.replaceColors(image);

        assertEquals(GREEN, getColor(result, 0, 0));
    }

    @Test
    void testNonMatchingColorRemainsUnchanged() {
        BufferedImage image = new BufferedImage(
            1, 1, BufferedImage.TYPE_INT_RGB
        );

        image.setRGB(0, 0, BLUE);

        ImageColorReplacer replacer =
            new DistanceImageColorReplacer(
                distanceFinder, RED, GREEN, 0
            );

        BufferedImage result = replacer.replaceColors(image);

        assertEquals(BLUE, getColor(result, 0, 0));
    }

    @Test
    void testColorWithinThreshold() {
        BufferedImage image = new BufferedImage(
            1, 1, BufferedImage.TYPE_INT_RGB
        );

        image.setRGB(0, 0, 0xF50000);

        ImageColorReplacer replacer =
            new DistanceImageColorReplacer(
                distanceFinder, RED, GREEN, 20
            );

        BufferedImage result = replacer.replaceColors(image);

        assertEquals(GREEN, getColor(result, 0, 0));
    }

    @Test
    void testColorOutsideThreshold() {
        BufferedImage image = new BufferedImage(
            1, 1, BufferedImage.TYPE_INT_RGB
        );

        image.setRGB(0, 0, 0xE00000);

        ImageColorReplacer replacer =
            new DistanceImageColorReplacer(
                distanceFinder, RED, GREEN, 20
            );

        BufferedImage result = replacer.replaceColors(image);

        assertEquals(0xE00000, getColor(result, 0, 0));
    }

    @Test
    void testColorExactlyAtThreshold() {
        BufferedImage image = new BufferedImage(
            1, 1, BufferedImage.TYPE_INT_RGB
        );

        image.setRGB(0, 0, 0xEB0000);

        ImageColorReplacer replacer =
            new DistanceImageColorReplacer(
                distanceFinder, RED, GREEN, 20
            );

        BufferedImage result = replacer.replaceColors(image);

        assertEquals(GREEN, getColor(result, 0, 0));
    }

    @Test
    void testMultiplePixels() {
        BufferedImage image = new BufferedImage(
            2, 2, BufferedImage.TYPE_INT_RGB
        );

        image.setRGB(0, 0, RED);
        image.setRGB(1, 0, BLUE);
        image.setRGB(0, 1, RED);
        image.setRGB(1, 1, WHITE);

        ImageColorReplacer replacer =
            new DistanceImageColorReplacer(
                distanceFinder, RED, GREEN, 0
            );

        BufferedImage result = replacer.replaceColors(image);

        assertEquals(GREEN, getColor(result, 0, 0));
        assertEquals(BLUE, getColor(result, 1, 0));
        assertEquals(GREEN, getColor(result, 0, 1));
        assertEquals(WHITE, getColor(result, 1, 1));
    }

    @Test
    void testMaximumThresholdReplacesAllPixels() {
        BufferedImage image = new BufferedImage(
            2, 2, BufferedImage.TYPE_INT_RGB
        );

        image.setRGB(0, 0, BLACK);
        image.setRGB(1, 0, WHITE);
        image.setRGB(0, 1, BLUE);
        image.setRGB(1, 1, RED);

        ImageColorReplacer replacer =
            new DistanceImageColorReplacer(
                distanceFinder, BLACK, GREEN, 442
            );

        BufferedImage result = replacer.replaceColors(image);

        for (int y = 0; y < result.getHeight(); y++) {
            for (int x = 0; x < result.getWidth(); x++) {
                assertEquals(GREEN, getColor(result, x, y));
            }
        }
    }

    @Test
    void testOriginalImageIsUnchanged() {
        BufferedImage image = new BufferedImage(
            1, 1, BufferedImage.TYPE_INT_RGB
        );

        image.setRGB(0, 0, RED);

        ImageColorReplacer replacer =
            new DistanceImageColorReplacer(
                distanceFinder, RED, GREEN, 0
            );

        BufferedImage result = replacer.replaceColors(image);

        assertEquals(RED, getColor(image, 0, 0));
        assertEquals(GREEN, getColor(result, 0, 0));
        assertNotSame(image, result);
    }

    @Test
    void testImageDimensionsArePreserved() {
        BufferedImage image = new BufferedImage(
            5, 3, BufferedImage.TYPE_INT_RGB
        );

        ImageColorReplacer replacer =
            new DistanceImageColorReplacer(
                distanceFinder, RED, GREEN, 30
            );

        BufferedImage result = replacer.replaceColors(image);

        assertEquals(image.getWidth(), result.getWidth());
        assertEquals(image.getHeight(), result.getHeight());
    }
}

