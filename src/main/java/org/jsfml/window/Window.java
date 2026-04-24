package org.jsfml.window;

import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferStrategy;
import java.util.Optional;

public class Window {
    private final VideoMode mode;
    private final String title;
    private final Frame frame;
    private Event eventPolled = null;
    private boolean isOpen = true;
    private final Canvas canvas;
    private BufferStrategy bs;
    private Graphics g = null;

    public Window(VideoMode mode, String title, WindowEnums.Style style, WindowEnums.State state) {
        this.mode = mode;
        this.title = title;
        this.frame = new Frame();
        frame.setSize(mode.getModeSize().x.intValue(), mode.getModeSize().y.intValue());
        frame.setTitle(title);
        frame.setVisible(true);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                eventPolled = new Event.Closed();
            }

            @Override
            public void windowClosed(WindowEvent e) {
                isOpen = false;
            }
        });
        frame.setLocation(
                (Toolkit.getDefaultToolkit().getScreenSize().width - frame.getWidth()) / 2,
                (Toolkit.getDefaultToolkit().getScreenSize().height - frame.getHeight()) / 2
        );
        canvas = new Canvas();
        frame.add(canvas);
        canvas.setSize(mode.getModeSize().x.intValue(), mode.getModeSize().y.intValue());
        canvas.createBufferStrategy(mode.getModeBitsPerPixel());
        canvas.setFocusable(true);
        canvas.requestFocus();
        bs = canvas.getBufferStrategy();
        g = bs.getDrawGraphics();

        g.setColor(Color.BLACK);
        g.fillRect(0, 0, mode.getModeSize().x.intValue(), mode.getModeSize().y.intValue());
        g.dispose();
        bs.show();
    }

    public Window(VideoMode mode, String title) {
        this(mode, title, WindowEnums.Style.Default, WindowEnums.State.Windowed);
    }

    public Optional<Event> pollEvent() {
        Event e = this.eventPolled;
        eventPolled = null;
        return Optional.ofNullable(e);
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void close() {
        this.frame.dispose();
    }

    public void clear() {
        do {
            do {
                // Dispose previous graphics before getting new ones
                if (g != null) {
                    g.dispose();
                    g = null;
                }

                g = bs.getDrawGraphics();
                g.setColor(Color.BLACK);
                g.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

            } while (bs.contentsRestored()); // Redraw if buffer was restored

            // Don't call bs.show() here — leave that to display()

        } while (bs.contentsLost()); // Retry if buffer was lost mid-draw
    }

    public void display() {
        if (!bs.contentsLost()) {
            bs.show();
        }
        // Sync to monitor refresh rate on Linux/X11 to prevent tearing
        Toolkit.getDefaultToolkit().sync();
    }
}
