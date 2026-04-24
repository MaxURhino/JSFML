package org.jsfml.window;

import org.jsfml.system.Vector2;

public interface Event {
    final class Closed implements Event {}

    record Resized(Vector2.Vector2u size) implements Event {}

    final class FocusLost implements Event {}

    final class FocusGained implements Event {}

    record TextEntered(int unicode) implements Event {}
}
