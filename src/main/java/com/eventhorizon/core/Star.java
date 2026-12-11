package com.eventhorizon.core;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** A star follows a simplified Newtonian-style attraction model for visual learning. */
public class Star extends CelestialBody {
    private boolean captured;
    private double radius = 7.0;
    public Star(double x, double y, double vx, double vy, double mass) { super(x,y,vx,vy,mass); }
    public boolean isCaptured() { return captured; }
    @Override public void update(double dt, BlackHole bh) {
        if (captured) return;
        double dx=bh.getX()-getX(), dy=bh.getY()-getY();
        double d2=Math.max(dx*dx+dy*dy,250), d=Math.sqrt(d2);
        if (d < bh.getRocheRadiusPx()) { dampVelocity(0.994); radius=Math.max(2.0,radius*0.999); }
        if (d <= bh.getScreenRadiusPx()) { captured=true; return; }
        double force=(bh.getMass()*26.0)/d2;
        accelerate(dx/d*force,dy/d*force,dt); move(dt);
    }
    @Override public void render(GraphicsContext gc) {
        if (captured) return;
        gc.setFill(Color.web("#F59E0B")); gc.fillOval(getX()-radius,getY()-radius,radius*2,radius*2);
        gc.setStroke(Color.web("#FDE68A")); gc.strokeOval(getX()-radius*1.4,getY()-radius*.45,radius*2.8,radius*.9);
    }
}
