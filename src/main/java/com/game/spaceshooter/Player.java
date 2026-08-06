package com.game.spaceshooter;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Path2D;

/** Player ship: movement, fire rate, spread power-up and respawn invulnerability. */
public class Player extends Entity {

    public static final double SPEED = 320;
    private static final double FIRE_INTERVAL = 0.18;
    private static final double INVULNERABLE_TIME = 2.0;

    private double fireCooldown;
    private double invulnerable;
    private int spreadLevel = 1;
    private double spreadTimer;

    public Player(double x, double y) {
        super(x, y, 30, 34);
    }

    @Override
    public void update(double dt) {
        super.update(dt);
        fireCooldown = Math.max(0, fireCooldown - dt);
        invulnerable = Math.max(0, invulnerable - dt);
        if (spreadLevel > 1) {
            spreadTimer -= dt;
            if (spreadTimer <= 0) {
                spreadLevel = 1;
            }
        }
    }

    public void clampTo(int panelWidth, int panelHeight) {
        x = Math.max(width / 2, Math.min(panelWidth - width / 2, x));
        y = Math.max(height / 2, Math.min(panelHeight - height / 2, y));
    }

    public boolean canFire() {
        return fireCooldown <= 0;
    }

    public void resetFireCooldown() {
        fireCooldown = FIRE_INTERVAL;
    }

    public int getSpreadLevel() {
        return spreadLevel;
    }

    public void applySpread(double duration) {
        spreadLevel = 3;
        spreadTimer = duration;
    }

    public void makeInvulnerable() {
        invulnerable = INVULNERABLE_TIME;
    }

    public boolean isInvulnerable() {
        return invulnerable > 0;
    }

    public void setVelocity(double vx, double vy) {
        this.vx = vx;
        this.vy = vy;
    }

    @Override
    public void render(Graphics2D g) {
        if (isInvulnerable() && (int) (invulnerable * 10) % 2 == 0) {
            return;
        }
        Path2D hull = new Path2D.Double();
        hull.moveTo(x, y - height / 2);
        hull.lineTo(x + width / 2, y + height / 2);
        hull.lineTo(x, y + height / 4);
        hull.lineTo(x - width / 2, y + height / 2);
        hull.closePath();

        g.setColor(new Color(90, 200, 255));
        g.fill(hull);
        g.setColor(Color.WHITE);
        g.setStroke(new BasicStroke(1.5f));
        g.draw(hull);

        g.setColor(new Color(255, 170, 60, 200));
        g.fillOval((int) (x - 4), (int) (y + height / 4), 8, 12);
    }
}
