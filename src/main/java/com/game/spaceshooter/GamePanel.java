package com.game.spaceshooter;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import javax.swing.JPanel;
import javax.swing.Timer;

/** Renders and drives the game: input, simulation, collisions and HUD. */
public class GamePanel extends JPanel {

    private static final long serialVersionUID = 1L;

    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;

    private static final int FRAME_DELAY_MS = 16;
    private static final int STARTING_LIVES = 3;
    private static final double BULLET_SPEED = 520;
    private static final double SPREAD_DURATION = 10.0;

    private enum State {
        MENU, PLAYING, PAUSED, GAME_OVER
    }

    private final Random random = new Random();
    private final Set<Integer> pressedKeys = new HashSet<>();
    private final List<Bullet> bullets = new ArrayList<>();
    private final List<Enemy> enemies = new ArrayList<>();
    private final List<PowerUp> powerUps = new ArrayList<>();
    private final List<Particle> particles = new ArrayList<>();
    private final StarField starField = new StarField(WIDTH, HEIGHT, random);
    private final Timer timer = new Timer(FRAME_DELAY_MS, e -> tick());

    private Player player;
    private State state = State.MENU;
    private int score;
    private int highScore;
    private int lives;
    private int wave;
    private int enemiesToSpawn;
    private double spawnCooldown;
    private double waveBreak;
    private long lastFrameNanos;

    public GamePanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(new Color(6, 8, 22));
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyPressed(e.getKeyCode());
            }

            @Override
            public void keyReleased(KeyEvent e) {
                pressedKeys.remove(e.getKeyCode());
            }
        });
        resetGame();
    }

    public void start() {
        requestFocusInWindow();
        lastFrameNanos = System.nanoTime();
        timer.start();
    }

    private void handleKeyPressed(int keyCode) {
        pressedKeys.add(keyCode);
        switch (keyCode) {
            case KeyEvent.VK_ENTER:
                if (state == State.MENU || state == State.GAME_OVER) {
                    resetGame();
                    state = State.PLAYING;
                }
                break;
            case KeyEvent.VK_P:
                if (state == State.PLAYING) {
                    state = State.PAUSED;
                } else if (state == State.PAUSED) {
                    state = State.PLAYING;
                }
                break;
            case KeyEvent.VK_ESCAPE:
                if (state == State.PLAYING || state == State.PAUSED) {
                    state = State.GAME_OVER;
                }
                break;
            default:
                break;
        }
    }

    private void resetGame() {
        bullets.clear();
        enemies.clear();
        powerUps.clear();
        particles.clear();
        player = new Player(WIDTH / 2.0, HEIGHT - 70.0);
        score = 0;
        lives = STARTING_LIVES;
        wave = 0;
        enemiesToSpawn = 0;
        waveBreak = 1.0;
        spawnCooldown = 0;
    }

    private void tick() {
        long now = System.nanoTime();
        double dt = Math.min(0.05, (now - lastFrameNanos) / 1_000_000_000.0);
        lastFrameNanos = now;

        starField.update(dt);
        if (state == State.PLAYING) {
            updateGame(dt);
        }
        repaint();
    }

    private void updateGame(double dt) {
        handleMovementInput();
        handleShootingInput();

        player.update(dt);
        player.clampTo(WIDTH, HEIGHT);
        updateWaves(dt);

        for (Enemy enemy : enemies) {
            enemy.update(dt);
            Bullet shot = enemy.tryFire(random);
            if (shot != null) {
                bullets.add(shot);
            }
            if (enemy.getY() - 40 > HEIGHT) {
                enemy.kill();
            }
        }
        bullets.forEach(bullet -> bullet.update(dt));
        powerUps.forEach(powerUp -> powerUp.update(dt));
        particles.forEach(particle -> particle.update(dt));

        handleCollisions();
        cullOffScreen();
        removeDead(bullets);
        removeDead(enemies);
        removeDead(powerUps);
        removeDead(particles);
    }

    private void handleMovementInput() {
        double vx = 0;
        double vy = 0;
        if (pressedKeys.contains(KeyEvent.VK_LEFT) || pressedKeys.contains(KeyEvent.VK_A)) {
            vx -= Player.SPEED;
        }
        if (pressedKeys.contains(KeyEvent.VK_RIGHT) || pressedKeys.contains(KeyEvent.VK_D)) {
            vx += Player.SPEED;
        }
        if (pressedKeys.contains(KeyEvent.VK_UP) || pressedKeys.contains(KeyEvent.VK_W)) {
            vy -= Player.SPEED;
        }
        if (pressedKeys.contains(KeyEvent.VK_DOWN) || pressedKeys.contains(KeyEvent.VK_S)) {
            vy += Player.SPEED;
        }
        player.setVelocity(vx, vy);
    }

    private void handleShootingInput() {
        boolean firing = pressedKeys.contains(KeyEvent.VK_SPACE);
        if (!firing || !player.canFire()) {
            return;
        }
        player.resetFireCooldown();
        double nose = player.getY() - 20;
        bullets.add(new Bullet(player.getX(), nose, 0, -BULLET_SPEED, true));
        if (player.getSpreadLevel() > 1) {
            bullets.add(new Bullet(player.getX(), nose, -170, -BULLET_SPEED, true));
            bullets.add(new Bullet(player.getX(), nose, 170, -BULLET_SPEED, true));
        }
    }

    private void updateWaves(double dt) {
        if (enemiesToSpawn == 0 && enemies.isEmpty()) {
            waveBreak -= dt;
            if (waveBreak <= 0) {
                wave++;
                enemiesToSpawn = 4 + wave * 2;
                waveBreak = 2.5;
            }
            return;
        }
        if (enemiesToSpawn > 0) {
            spawnCooldown -= dt;
            if (spawnCooldown <= 0) {
                spawnEnemy();
                enemiesToSpawn--;
                spawnCooldown = Math.max(0.25, 0.9 - wave * 0.05);
            }
        }
    }

    private void spawnEnemy() {
        Enemy.Type type;
        int roll = random.nextInt(100);
        if (wave >= 3 && roll < 20) {
            type = Enemy.Type.TANK;
        } else if (wave >= 2 && roll < 55) {
            type = Enemy.Type.WEAVER;
        } else {
            type = Enemy.Type.GRUNT;
        }
        double x = 60 + random.nextDouble() * (WIDTH - 120);
        double speedScale = 1 + wave * 0.06;
        enemies.add(new Enemy(x, -30, type, speedScale, random));
    }

    private void handleCollisions() {
        for (Bullet bullet : bullets) {
            if (!bullet.isAlive()) {
                continue;
            }
            if (bullet.isFromPlayer()) {
                for (Enemy enemy : enemies) {
                    if (bullet.collidesWith(enemy)) {
                        bullet.kill();
                        if (enemy.damage(1)) {
                            score += enemy.getType().getScore();
                            spawnExplosion(enemy.getX(), enemy.getY(), enemy.getColor(), 22);
                            maybeDropPowerUp(enemy.getX(), enemy.getY());
                        } else {
                            spawnExplosion(bullet.getX(), bullet.getY(), Color.WHITE, 5);
                        }
                        break;
                    }
                }
            } else if (bullet.collidesWith(player)) {
                bullet.kill();
                damagePlayer();
            }
        }

        for (Enemy enemy : enemies) {
            if (enemy.collidesWith(player)) {
                enemy.kill();
                spawnExplosion(enemy.getX(), enemy.getY(), enemy.getColor(), 22);
                damagePlayer();
            }
        }

        for (PowerUp powerUp : powerUps) {
            if (powerUp.collidesWith(player)) {
                powerUp.kill();
                if (powerUp.getKind() == PowerUp.Kind.SPREAD) {
                    player.applySpread(SPREAD_DURATION);
                } else {
                    lives++;
                }
            }
        }
    }

    private void maybeDropPowerUp(double x, double y) {
        int roll = random.nextInt(100);
        if (roll < 12) {
            powerUps.add(new PowerUp(x, y, PowerUp.Kind.SPREAD));
        } else if (roll < 16) {
            powerUps.add(new PowerUp(x, y, PowerUp.Kind.LIFE));
        }
    }

    private void damagePlayer() {
        if (player.isInvulnerable()) {
            return;
        }
        spawnExplosion(player.getX(), player.getY(), new Color(120, 200, 255), 30);
        lives--;
        if (lives <= 0) {
            highScore = Math.max(highScore, score);
            state = State.GAME_OVER;
            return;
        }
        player = new Player(WIDTH / 2.0, HEIGHT - 70.0);
        player.makeInvulnerable();
    }

    private void spawnExplosion(double x, double y, Color color, int count) {
        for (int i = 0; i < count; i++) {
            double angle = random.nextDouble() * Math.PI * 2;
            double speed = 40 + random.nextDouble() * 180;
            particles.add(new Particle(x, y, Math.cos(angle) * speed, Math.sin(angle) * speed,
                    0.3 + random.nextDouble() * 0.5, color));
        }
    }

    private void cullOffScreen() {
        for (Bullet bullet : bullets) {
            if (bullet.getY() < -20 || bullet.getY() > HEIGHT + 20
                    || bullet.getX() < -20 || bullet.getX() > WIDTH + 20) {
                bullet.kill();
            }
        }
        for (PowerUp powerUp : powerUps) {
            if (powerUp.getY() > HEIGHT + 20) {
                powerUp.kill();
            }
        }
    }

    private static void removeDead(List<? extends Entity> entities) {
        Iterator<? extends Entity> iterator = entities.iterator();
        while (iterator.hasNext()) {
            if (!iterator.next().isAlive()) {
                iterator.remove();
            }
        }
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        starField.render(g);
        particles.forEach(particle -> particle.render(g));
        powerUps.forEach(powerUp -> powerUp.render(g));
        bullets.forEach(bullet -> bullet.render(g));
        enemies.forEach(enemy -> enemy.render(g));
        if (state == State.PLAYING || state == State.PAUSED) {
            player.render(g);
            drawHud(g);
        }
        drawOverlay(g);
    }

    private void drawHud(Graphics2D g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 15));
        g.drawString("Score " + score, 14, 24);
        g.drawString("Lives " + lives, 14, 44);
        g.drawString("Wave " + wave, WIDTH - 90, 24);
        if (player.getSpreadLevel() > 1) {
            g.setColor(new Color(120, 255, 170));
            g.drawString("SPREAD", WIDTH - 90, 44);
        }
    }

    private void drawOverlay(Graphics2D g) {
        if (state == State.PLAYING) {
            return;
        }
        g.setColor(new Color(0, 0, 0, 170));
        g.fillRect(0, 0, WIDTH, HEIGHT);
        g.setColor(Color.WHITE);

        switch (state) {
            case MENU:
                drawCentered(g, "SPACE SHOOTER", 44, HEIGHT / 2 - 60);
                drawCentered(g, "Arrows / WASD to move, SPACE to shoot", 18, HEIGHT / 2);
                drawCentered(g, "P pauses, ESC ends the run", 18, HEIGHT / 2 + 26);
                drawCentered(g, "Press ENTER to play", 22, HEIGHT / 2 + 70);
                break;
            case PAUSED:
                drawCentered(g, "PAUSED", 40, HEIGHT / 2 - 10);
                drawCentered(g, "Press P to resume", 18, HEIGHT / 2 + 30);
                break;
            case GAME_OVER:
                drawCentered(g, "GAME OVER", 44, HEIGHT / 2 - 50);
                drawCentered(g, "Score " + score + "   High " + Math.max(highScore, score),
                        22, HEIGHT / 2);
                drawCentered(g, "Press ENTER to play again", 18, HEIGHT / 2 + 44);
                break;
            default:
                break;
        }
    }

    private void drawCentered(Graphics2D g, String text, int fontSize, int y) {
        g.setFont(new Font("SansSerif", Font.BOLD, fontSize));
        int textWidth = g.getFontMetrics().stringWidth(text);
        g.drawString(text, (WIDTH - textWidth) / 2, y);
    }
}
