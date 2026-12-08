package io.github.BushyMustache.centroidFinder;

import java.awt.image.BufferedImage;

/**
 * Replaces pixels whose color distance from a source
 * color is within a specified threshold.
 */
public class DistanceImageColorReplacer implements ImageColorReplacer {

    private final ColorDistanceFinder distanceFinder;
    private final int sourceColor;
    private final int replacementColor;
    private final int threshold;

    public DistanceImageColorReplacer(
        ColorDistanceFinder distanceFinder,
        int sourceColor,
        int replacementColor,
        int threshold
    ) {
        this.distanceFinder = distanceFinder;
        this.sourceColor = sourceColor;
        this.replacementColor = replacementColor;
        this.threshold = threshold;
    }

    @Override
    public BufferedImage replaceColors(BufferedImage image) {
        BufferedImage modifiedImage = new BufferedImage(
            image.getWidth(),
            image.getHeight(),
            BufferedImage.TYPE_INT_RGB
        );

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int color = image.getRGB(x, y) & 0xFFFFFF;
                double distance = distanceFinder.distance(color, sourceColor);

                if (distance <= threshold) {
                    modifiedImage.setRGB(x, y, replacementColor);
                } else {
                    modifiedImage.setRGB(x, y, color);
                }
            }
        }
        return modifiedImage;
    }
}
