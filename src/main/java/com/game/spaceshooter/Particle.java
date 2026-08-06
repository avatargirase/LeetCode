package com.game.spaceshooter;

import java.awt.Color;
import java.awt.Graphics2D;

/** Short-lived explosion spark that fades out over its lifespan. */
public class Particle extends Entity {

    private final double lifespan;
    private final Color color;
    private double life;

    public Particle(double x, double y, double vx, double vy, double lifespan, Color color) {
        super(x, y, 3, 3);
        this.vx = vx;
        this.vy = vy;
        this.lifespan = lifespan;
        this.life = lifespan;
        this.color = color;
    }

    @Override
    public void update(double dt) {
        super.update(dt);
        life -= dt;
        if (life <= 0) {
            kill();
        }
    }

    @Override
    public void render(Graphics2D g) {
        int alpha = (int) Math.max(0, Math.min(255, 255 * (life / lifespan)));
        g.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha));
        g.fillRect((int) x, (int) y, 3, 3);
    }
}
