


import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

public class Main {
    public static void main(String[] args) {
        final int WIDTH = 800;
        final int HEIGHT = 600;
        final int N_PARTICLES = 2000;
        final boolean uncapped;

        if (args.length == 0) {
            uncapped = false;
        } else if (args.length == 1 && args[0].equals("--uncapped")) {
            uncapped = true;
        } else {
            System.err.println("Usage: java Main [--uncapped]");
            return;
        }

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Particle Fire");
            Screen screen = new Screen(WIDTH, HEIGHT);
            Swarm swarm = new Swarm(N_PARTICLES);

            frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.add(screen);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            // Game loop with an optional delay matching the original SDL version.
            Thread loop = new Thread(() -> {
                long fpsStart = System.nanoTime();
                long fpsFrames = 0;

                while (true) {
                    swarm.update();
                    swarm.draw(screen);
                    screen.blur();
                    screen.repaint();

                    if (!uncapped) {
                        try {
                            Thread.sleep(2);   // ~500 theoretical FPS, same idea as SDL_Delay(2)
                        } catch (InterruptedException e) {
                            break;
                        }
                    }

                    fpsFrames++;
                    long fpsNow = System.nanoTime();
                    long fpsElapsed = fpsNow - fpsStart;
                    if (fpsElapsed >= 1_000_000_000L) {
                        double fps = fpsFrames * 1_000_000_000.0 / fpsElapsed;
                        System.out.printf("\rFPS: %6.1f", fps);
                        System.out.flush();
                        fpsStart = fpsNow;
                        fpsFrames = 0;
                    }
                }
            });
            loop.setDaemon(true);
            loop.start();
        });
    }
}

