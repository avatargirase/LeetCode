package com.game.spaceshooter;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

/** Base class for anything simulated in the world: position, velocity, box collision. */
public abstract class Entity {

    protected double x;
    protected double y;
    protected double vx;
    protected double vy;
    protected final double width;
    protected final double height;
    protected boolean alive = true;

    protected Entity(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void update(double dt) {
        x += vx * dt;
        y += vy * dt;
    }

    public abstract void render(Graphics2D g);

    public Rectangle2D bounds() {
        return new Rectangle2D.Double(x - width / 2, y - height / 2, width, height);
    }

    public boolean collidesWith(Entity other) {
        return alive && other.alive && bounds().intersects(other.bounds());
    }

    public boolean isAlive() {
        return alive;
    }

    public void kill() {
        alive = false;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}
