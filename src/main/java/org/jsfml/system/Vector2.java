package org.jsfml.system;

import cpp.UnsignedInteger;

/**
 * Class template for manipulating
 * 2-dimensional vectors
 */
@SuppressWarnings("unchecked")
public abstract class Vector2<T extends Number> {
    public final T x, y;

    /**
     * Construct the vector from cartesian coordinates
     *
     * @param x X coordinate
     * @param y Y coordinate
     */
    public Vector2(T x, T y) {
        this.x = x;
        this.y = y;
    }

    public static class Vector2i extends Vector2<Integer> {
        /**
         * Default constructor
         * <br>
         * Creates a {@code Vector2(0, 0)}
         */
        public Vector2i() {
            super(0, 0);
        }

        /**
         * Construct the vector from cartesian coordinates
         *
         * @param x X coordinate
         * @param y Y coordinate
         */
        public Vector2i(Integer x, Integer y) {
            super(x, y);
        }
    }
    public static class Vector2u extends Vector2<UnsignedInteger> {
        /**
         * Default constructor
         * <br>
         * Creates a {@code Vector2(0, 0)}
         */
        public Vector2u() {
            super(UnsignedInteger.valueOf(0), UnsignedInteger.valueOf(0));
        }

        /**
         * Construct the vector from cartesian coordinates
         *
         * @param x X coordinate
         * @param y Y coordinate
         */
        public Vector2u(int x, int y) {
            super(UnsignedInteger.valueOf(x), UnsignedInteger.valueOf(y));
        }

        /**
         * Construct the vector from cartesian coordinates
         *
         * @param x X coordinate
         * @param y Y coordinate
         */
        public Vector2u(UnsignedInteger x, UnsignedInteger y) {
            super(x, y);
        }
    }
    public static class Vector2f extends Vector2<Float> {
        /**
         * Default constructor
         * <br>
         * Creates a {@code Vector2(0, 0)}
         */
        public Vector2f() {
            super(0.f, 0.f);
        }

        /**
         * Construct the vector from cartesian coordinates
         *
         * @param x X coordinate
         * @param y Y coordinate
         */
        public Vector2f(Float x, Float y) {
            super(x, y);
        }
    }
}
