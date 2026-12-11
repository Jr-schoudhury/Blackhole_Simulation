package com.eventhorizon.core;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Lightweight test particle used to demonstrate gravitational bending. */
public class Photon extends CelestialBody {
    private boolean captured;
    public Photon(double x, double y, double vx, double vy) { super(x, y, vx, vy, 0); }
    public boolean isCaptured() { return captured; }
    @Override public void update(double dt, BlackHole bh) {
        if (captured) return;
        double dx=bh.getX()-getX(), dy=bh.getY()-getY();
        double d2=Math.max(dx*dx+dy*dy, 400), d=Math.sqrt(d2);
        double force=(bh.getMass()*24.0)/d2;
        accelerate(dx/d*force, dy/d*force, dt);
        move(dt);
        if (Math.hypot(bh.getX()-getX(), bh.getY()-getY()) < bh.getScreenRadiusPx()) captured=true;
    }
    @Override public void render(GraphicsContext gc) {
        if (captured) return;
        gc.setFill(Color.web("#FFF2A6")); gc.fillOval(getX()-2.5,getY()-2.5,5,5);
    }
}
