package com.eventhorizon.core;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Central object. Its adjustable values are encapsulated behind validated setters. */
public class BlackHole extends CelestialBody {
    private double spin;
    private double diskDensity;

    public BlackHole(double x, double y, double solarMass, double spin, double diskDensity) {
        super(x, y, 0, 0, solarMass);
        setSpin(spin); setDiskDensity(diskDensity);
    }
    public void setMassForSimulation(double solarMass) { setMassValue(clamp(solarMass, 2.0, 50.0)); }
    public double getSpin() { return spin; }
    public void setSpin(double spin) { this.spin = clamp(spin, 0.0, 0.99); }
    public double getDiskDensity() { return diskDensity; }
    public void setDiskDensity(double density) { diskDensity = clamp(density, 0.0, 100.0); }
    public double getSchwarzschildRadiusKm() { return getMass() * 2.95; }
    public double getPhotonSphereKm() { return getSchwarzschildRadiusKm() * 1.5; }
    public double getHawkingTempNanoKelvin() { return 61.7 / Math.max(getMass(), 0.01); }
    public double getScreenRadiusPx() { return 26.0 + getMass() * 1.15; }
    public double getRocheRadiusPx() { return getScreenRadiusPx() * 2.5; }
    private double clamp(double v, double min, double max) { return Math.max(min, Math.min(max, v)); }

    @Override public void update(double deltaTime, BlackHole ignored) { /* The central black hole remains fixed. */ }
    @Override public void render(GraphicsContext gc) {
        double r = getScreenRadiusPx();
        gc.setFill(Color.web("#FF9B42", 0.10 + diskDensity / 150.0));
        gc.fillOval(getX()-r*2.0, getY()-r*0.72, r*4.0, r*1.44);
        gc.setStroke(Color.web("#FDE68A", 0.78)); gc.setLineWidth(3.0);
        gc.strokeOval(getX()-r*1.48, getY()-r*1.48, r*2.96, r*2.96);
        gc.setFill(Color.web("#05070D")); gc.fillOval(getX()-r, getY()-r, r*2, r*2);
        gc.setStroke(Color.web("#FFC174")); gc.setLineWidth(2.0);
        gc.strokeOval(getX()-r, getY()-r, r*2, r*2);
    }
}
