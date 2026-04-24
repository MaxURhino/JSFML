package test;

import org.jsfml.graphics.*;
import org.jsfml.window.Event;
import org.jsfml.window.VideoMode;

import java.awt.*;
import java.util.Optional;

public class Test {
    public static void main(String[] args) {
        RenderWindow window = new RenderWindow(new VideoMode(1152, 648), "Window!");

        final long TARGET_FPS = 60;
        final long FRAME_TIME_NS = 1_000_000_000L / TARGET_FPS;
        long lastTime = System.nanoTime();

        while (window.isOpen()) {
            Optional<Event> event = window.pollEvent();
            if (event.isPresent() && event.get() instanceof Event.Closed) {
                window.close();
            }

            window.clear();
            window.display();

            // Sleep precisely for the remaining frame time
            long now = System.nanoTime();
            long elapsed = now - lastTime;
            long sleepNs = FRAME_TIME_NS - elapsed;

            if (sleepNs > 0) {
                try {
                    Thread.sleep(sleepNs / 1_000_000, (int)(sleepNs % 1_000_000));
                } catch (InterruptedException ignored) {}
            }

            lastTime = System.nanoTime();
        }
    }
}
