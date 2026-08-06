package com.game.spaceshooter;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;

/** Collectible dropped by destroyed enemies. */
public class PowerUp extends Entity {

    public enum Kind {
        SPREAD, LIFE
    }

    private final Kind kind;

    public PowerUp(double x, double y, Kind kind) {
        super(x, y, 18, 18);
        this.kind = kind;
        this.vy = 90;
    }

    public Kind getKind() {
        return kind;
    }

    @Override
    public void render(Graphics2D g) {
        g.setColor(kind == Kind.SPREAD ? new Color(120, 255, 170) : new Color(255, 120, 190));
        g.fillOval((int) (x - width / 2), (int) (y - height / 2), (int) width, (int) height);
        g.setColor(Color.BLACK);
        g.setFont(new Font("SansSerif", Font.BOLD, 12));
        g.drawString(kind == Kind.SPREAD ? "S" : "+", (int) (x - 4), (int) (y + 4));
    }
}
