package com.game.spaceshooter;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Random;

/** Parallax background of drifting stars. */
public class StarField {

    private static final int STAR_COUNT = 140;

    private final int width;
    private final int height;
    private final Random random;
    private final double[] xs = new double[STAR_COUNT];
    private final double[] ys = new double[STAR_COUNT];
    private final double[] speeds = new double[STAR_COUNT];

    public StarField(int width, int height, Random random) {
        this.width = width;
        this.height = height;
        this.random = random;
        for (int i = 0; i < STAR_COUNT; i++) {
            xs[i] = random.nextDouble() * width;
            ys[i] = random.nextDouble() * height;
            speeds[i] = 20 + random.nextDouble() * 110;
        }
    }

    public void update(double dt) {
        for (int i = 0; i < STAR_COUNT; i++) {
            ys[i] += speeds[i] * dt;
            if (ys[i] > height) {
                ys[i] = 0;
                xs[i] = random.nextDouble() * width;
            }
        }
    }

    public void render(Graphics2D g) {
        for (int i = 0; i < STAR_COUNT; i++) {
            int shade = 120 + (int) (speeds[i]);
            g.setColor(new Color(Math.min(255, shade), Math.min(255, shade), 255));
            int size = speeds[i] > 90 ? 2 : 1;
            g.fillRect((int) xs[i], (int) ys[i], size, size);
        }
    }
}
