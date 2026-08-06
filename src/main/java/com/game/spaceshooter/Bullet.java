package com.game.spaceshooter;

import java.awt.Color;
import java.awt.Graphics2D;

/** Projectile fired by the player or an enemy. */
public class Bullet extends Entity {

    private final boolean fromPlayer;

    public Bullet(double x, double y, double vx, double vy, boolean fromPlayer) {
        super(x, y, 4, 12);
        this.vx = vx;
        this.vy = vy;
        this.fromPlayer = fromPlayer;
    }

    public boolean isFromPlayer() {
        return fromPlayer;
    }

    @Override
    public void render(Graphics2D g) {
        g.setColor(fromPlayer ? new Color(255, 240, 120) : new Color(255, 90, 90));
        g.fillRoundRect((int) (x - width / 2), (int) (y - height / 2),
                (int) width, (int) height, 3, 3);
    }
}
