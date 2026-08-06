package com.game.spaceshooter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PlayerTest {

    @Test
    @DisplayName("player stays inside the play field")
    void clampKeepsPlayerOnScreen() {
        Player player = new Player(-500, 5000);
        player.clampTo(800, 600);
        assertTrue(player.getX() > 0 && player.getX() < 800);
        assertTrue(player.getY() > 0 && player.getY() < 600);
    }

    @Test
    @DisplayName("firing has a cooldown that recovers over time")
    void fireCooldown() {
        Player player = new Player(400, 500);
        assertTrue(player.canFire());
        player.resetFireCooldown();
        assertFalse(player.canFire());
        player.update(1.0);
        assertTrue(player.canFire());
    }

    @Test
    @DisplayName("spread power-up upgrades then expires back to a single shot")
    void spreadExpires() {
        Player player = new Player(400, 500);
        assertEquals(1, player.getSpreadLevel());
        player.applySpread(2.0);
        assertEquals(3, player.getSpreadLevel());
        player.update(1.0);
        assertEquals(3, player.getSpreadLevel());
        player.update(1.5);
        assertEquals(1, player.getSpreadLevel());
    }

    @Test
    @DisplayName("respawn invulnerability wears off")
    void invulnerabilityWearsOff() {
        Player player = new Player(400, 500);
        assertFalse(player.isInvulnerable());
        player.makeInvulnerable();
        assertTrue(player.isInvulnerable());
        player.update(2.5);
        assertFalse(player.isInvulnerable());
    }

    @Test
    @DisplayName("velocity drives movement")
    void velocityMovesPlayer() {
        Player player = new Player(400, 500);
        player.setVelocity(Player.SPEED, 0);
        player.update(0.5);
        assertEquals(400 + Player.SPEED * 0.5, player.getX(), 1e-9);
    }
}
