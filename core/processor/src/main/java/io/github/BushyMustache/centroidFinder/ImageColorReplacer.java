package io.github.BushyMustache.centroidFinder;

import java.awt.image.BufferedImage;

/**
 * Defines an operation that replaces selected colors
 * within an image.
 */
public interface ImageColorReplacer {
    BufferedImage replaceColors(BufferedImage image);
}