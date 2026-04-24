package org.jsfml.window;

import cpp.UnsignedInteger;
import org.jsfml.system.Vector2;

/**
 * VideoMode defines a video mode (size, bpp)
 */
public class VideoMode {
    private final Vector2.Vector2u modeSize;
    private final int modeBitsPerPixel;

    /**
     * Default constructor
     * <br>
     * This constructors initializes all members to 0.
     *
     */
    public VideoMode() {
        this(new Vector2.Vector2u(), 0);
    }

    /**
     * Construct the video mode with its attributes
     *
     * @param modeSize         Width and height in pixels
     * @param modeBitsPerPixel Pixel depths in bits per pixel
     */
    public VideoMode(Vector2.Vector2u modeSize, int modeBitsPerPixel) {
        this.modeSize = modeSize;
        this.modeBitsPerPixel = modeBitsPerPixel;
    }

    public VideoMode(Vector2.Vector2u modeSize) {
        this(modeSize, 32);
    }

    public VideoMode(UnsignedInteger width, UnsignedInteger height) {
        this(new Vector2.Vector2u(width, height));
    }

    public VideoMode(int width, int height) {
        this(UnsignedInteger.valueOf(width), UnsignedInteger.valueOf(height));
    }

    public Vector2.Vector2u getModeSize() {
        return modeSize;
    }

    public int getModeBitsPerPixel() {
        return modeBitsPerPixel;
    }
}
