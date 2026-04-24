package org.jsfml.window;

import cpp.UnsignedInteger;

public class ContextSettings {
    public enum Attribute {
        Default(0),
        Core(1),
        Debug(1 << 2);

        private final int value;

        Attribute(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }
    }

    UnsignedInteger depthBits = UnsignedInteger.valueOf(0);
}
