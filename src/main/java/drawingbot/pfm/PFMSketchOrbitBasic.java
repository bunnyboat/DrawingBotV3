package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchOrbitBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public int orbits = 3; // Number of orbital rings

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double dx = context.getX() - cx;
        double dy = context.getY() - cy;
        double theta = Math.atan2(dy, dx);
        double r = Math.sqrt(dx*dx + dy*dy);
        
        // Orbit pattern: elliptical orbits with varying eccentricity
        // Calculate orbit index based on radius
        double maxR = Math.min(pixels.getWidth(), pixels.getHeight()) * 0.45;
        double orbitRatio = r / maxR;
        
        // Create elliptical effect based on orbit
        double eccentricity = 0.3 + orbitRatio * 0.4;
        
        // Orbit angle with precession
        double orbitAngle = theta + orbitRatio * orbits * Math.PI;
        
        // Calculate tangent to elliptical orbit
        double tangentAngle = orbitAngle + Math.PI / 2;
        
        // Add slight wobble based on position
        double wobble = Math.sin(theta * orbits * 2) * 0.2;
        
        float angle = (float)Math.toDegrees(tangentAngle + wobble);
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
