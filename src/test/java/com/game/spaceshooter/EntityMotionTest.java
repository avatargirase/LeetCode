package com.game.spaceshooter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Color;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class EntityMotionTest {

    @Test
    @DisplayName("bullet travels along its velocity vector")
    void bulletMovesWithVelocity() {
        Bullet bullet = new Bullet(100, 200, 0, -500, true);
        bullet.update(0.1);
        assertEquals(100, bullet.getX(), 1e-9);
        assertEquals(150, bullet.getY(), 1e-9);
        assertTrue(bullet.isFromPlayer());
    }

    @Test
    @DisplayName("overlapping entities collide, distant ones do not")
    void collisionDetection() {
        Bullet bullet = new Bullet(100, 100, 0, 0, true);
        Enemy near = new Enemy(100, 100, Enemy.Type.GRUNT, 1, new java.util.Random(1));
        Enemy far = new Enemy(400, 100, Enemy.Type.GRUNT, 1, new java.util.Random(1));
        assertTrue(bullet.collidesWith(near));
        assertFalse(bullet.collidesWith(far));
    }

    @Test
    @DisplayName("dead entities never collide")
    void deadEntitiesDoNotCollide() {
        Bullet bullet = new Bullet(100, 100, 0, 0, true);
        Enemy enemy = new Enemy(100, 100, Enemy.Type.GRUNT, 1, new java.util.Random(1));
        enemy.kill();
        assertFalse(enemy.isAlive());
        assertFalse(bullet.collidesWith(enemy));
    }

    @Test
    @DisplayName("particles expire once their lifespan elapses")
    void particlesExpire() {
        Particle particle = new Particle(0, 0, 10, 10, 0.5, Color.WHITE);
        particle.update(0.4);
        assertTrue(particle.isAlive());
        particle.update(0.2);
        assertFalse(particle.isAlive());
    }

    @Test
    @DisplayName("power-ups drift downwards")
    void powerUpFalls() {
        PowerUp powerUp = new PowerUp(50, 0, PowerUp.Kind.SPREAD);
        powerUp.update(1.0);
        assertEquals(PowerUp.Kind.SPREAD, powerUp.getKind());
        assertTrue(powerUp.getY() > 0);
    }
}
