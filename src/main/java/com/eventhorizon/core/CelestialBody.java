package com.eventhorizon.core;

import javafx.scene.canvas.GraphicsContext;

/** Shared abstraction for every object drawn in the simulation. */
public abstract class CelestialBody {
    private double x, y, velocityX, velocityY;
    private double mass;

    protected CelestialBody(double x, double y, double velocityX, double velocityY, double mass) {
        this.x = x; this.y = y; this.velocityX = velocityX; this.velocityY = velocityY;
        this.mass = Math.max(0.0, mass);
    }

    public abstract void update(double deltaTime, BlackHole blackHole);
    public abstract void render(GraphicsContext graphics);

    protected void move(double deltaTime) { x += velocityX * deltaTime; y += velocityY * deltaTime; }
    protected void accelerate(double ax, double ay, double deltaTime) { velocityX += ax * deltaTime; velocityY += ay * deltaTime; }
    protected void dampVelocity(double factor) { velocityX *= factor; velocityY *= factor; }
    protected void setPosition(double x, double y) { this.x = x; this.y = y; }
    protected void setMassValue(double mass) { this.mass = Math.max(0.0, mass); }
    protected void setVelocity(double vx, double vy) { velocityX = vx; velocityY = vy; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getVelocityX() { return velocityX; }
    public double getVelocityY() { return velocityY; }
    public double getMass() { return mass; }
}
