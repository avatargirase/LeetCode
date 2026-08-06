package com.game.spaceshooter;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Path2D;
import java.util.Random;

/** Hostile ship. Type decides hit points, speed, score and movement/firing pattern. */
public class Enemy extends Entity {

    public enum Type {
        GRUNT(24, 24, 1, 100, 10, new Color(255, 140, 90)),
        WEAVER(22, 22, 1, 140, 15, new Color(200, 130, 255)),
        TANK(40, 36, 4, 60, 40, new Color(140, 255, 200));

        private final double width;
        private final double height;
        private final int hitPoints;
        private final double speed;
        private final int score;
        private final Color color;

        Type(double width, double height, int hitPoints, double speed, int score, Color color) {
            this.width = width;
            this.height = height;
            this.hitPoints = hitPoints;
            this.speed = speed;
            this.score = score;
            this.color = color;
        }

        public int getScore() {
            return score;
        }
    }

    private final Type type;
    private final double spawnX;
    private final double weavePhase;
    private int hitPoints;
    private double age;
    private double fireCooldown;

    public Enemy(double x, double y, Type type, double speedScale, Random random) {
        super(x, y, type.width, type.height);
        this.type = type;
        this.spawnX = x;
        this.hitPoints = type.hitPoints;
        this.weavePhase = random.nextDouble() * Math.PI * 2;
        this.vy = type.speed * speedScale;
        this.fireCooldown = 1.0 + random.nextDouble() * 2.0;
    }

    @Override
    public void update(double dt) {
        age += dt;
        if (type == Type.WEAVER) {
            x = spawnX + Math.sin(age * 2.5 + weavePhase) * 70;
            y += vy * dt;
        } else {
            super.update(dt);
        }
        fireCooldown -= dt;
    }

    /** Returns a bullet when this enemy shoots, otherwise {@code null}. */
    public Bullet tryFire(Random random) {
        if (type == Type.GRUNT || fireCooldown > 0) {
            return null;
        }
        fireCooldown = 1.5 + random.nextDouble() * 2.0;
        return new Bullet(x, y + height / 2, 0, 220, false);
    }

    public boolean damage(int amount) {
        hitPoints -= amount;
        if (hitPoints <= 0) {
            kill();
            return true;
        }
        return false;
    }

    public Type getType() {
        return type;
    }

    public Color getColor() {
        return type.color;
    }

    @Override
    public void render(Graphics2D g) {
        Path2D hull = new Path2D.Double();
        hull.moveTo(x, y + height / 2);
        hull.lineTo(x + width / 2, y - height / 2);
        hull.lineTo(x, y - height / 4);
        hull.lineTo(x - width / 2, y - height / 2);
        hull.closePath();

        g.setColor(type.color);
        g.fill(hull);
        g.setColor(Color.DARK_GRAY);
        g.draw(hull);

        if (type == Type.TANK) {
            g.setColor(Color.WHITE);
            g.drawString(String.valueOf(hitPoints), (int) (x - 4), (int) (y + 4));
        }
    }
}
