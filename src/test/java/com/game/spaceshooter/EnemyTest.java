package com.game.spaceshooter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class EnemyTest {

    private final Random random = new Random(42);

    @Test
    @DisplayName("grunt dies from a single hit, tank needs several")
    void hitPointsPerType() {
        Enemy grunt = new Enemy(100, 0, Enemy.Type.GRUNT, 1, random);
        assertTrue(grunt.damage(1));
        assertFalse(grunt.isAlive());

        Enemy tank = new Enemy(100, 0, Enemy.Type.TANK, 1, random);
        assertFalse(tank.damage(1));
        assertFalse(tank.damage(2));
        assertTrue(tank.damage(1));
        assertFalse(tank.isAlive());
    }

    @Test
    @DisplayName("weaver oscillates horizontally while descending")
    void weaverWeaves() {
        Enemy weaver = new Enemy(300, 0, Enemy.Type.WEAVER, 1, random);
        weaver.update(0.5);
        assertTrue(weaver.getY() > 0);
        assertTrue(Math.abs(weaver.getX() - 300) > 0);
    }

    @Test
    @DisplayName("grunts never shoot, other types shoot once their cooldown elapses")
    void firingBehaviour() {
        Enemy grunt = new Enemy(100, 0, Enemy.Type.GRUNT, 1, random);
        grunt.update(10);
        assertNull(grunt.tryFire(random));

        Enemy tank = new Enemy(100, 0, Enemy.Type.TANK, 1, random);
        assertNull(tank.tryFire(random));
        tank.update(10);
        Bullet shot = tank.tryFire(random);
        assertNotNull(shot);
        assertFalse(shot.isFromPlayer());
        assertNull(tank.tryFire(random));
    }

    @Test
    @DisplayName("speed scale accelerates descent")
    void speedScaleAffectsDescent() {
        Enemy slow = new Enemy(100, 0, Enemy.Type.GRUNT, 1, random);
        Enemy fast = new Enemy(100, 0, Enemy.Type.GRUNT, 2, random);
        slow.update(1);
        fast.update(1);
        assertTrue(fast.getY() > slow.getY());
    }

    @Test
    @DisplayName("tougher enemies award more score")
    void scoreOrdering() {
        assertEquals(10, Enemy.Type.GRUNT.getScore());
        assertTrue(Enemy.Type.WEAVER.getScore() > Enemy.Type.GRUNT.getScore());
        assertTrue(Enemy.Type.TANK.getScore() > Enemy.Type.WEAVER.getScore());
    }
}
