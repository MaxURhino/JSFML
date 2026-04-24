package org.jsfml.graphics;

import org.jsfml.window.VideoMode;
import org.jsfml.window.Window;

public class RenderWindow extends Window {
    public RenderWindow() {
        super(null, null);
    }

    public RenderWindow(VideoMode mode, String title) {
        super(mode, title);
    }
}
