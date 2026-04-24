package org.jsfml.window;

public class WindowEnums {
    public enum Style {
        None(0),
        Titlebar(1),
        Resize(1 << 1),
        Close(1 << 2),
        Default(Titlebar.getValue() | Resize.getValue() | Close.getValue());

        private final int value;

        Style(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }
    }

    public enum State {
        Windowed,
        Fullscreen
    }
}
