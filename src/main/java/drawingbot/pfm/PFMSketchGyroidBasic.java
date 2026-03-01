package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchGyroidBasic extends AbstractSketchPFM {

    public float scale = 0.02f; // Scale of gyroid pattern

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        double x = context.getX() * scale;
        double y = context.getY() * scale;
        
        // Gyroid pattern: triply periodic minimal surface approximation
        // sin(x)cos(y) + sin(y)cos(z) + sin(z)cos(x) = 0
        // Using 2D approximation with third dimension varying
        double z = 0;
        double gyroid = Math.sin(x) * Math.cos(y) + Math.sin(y) * Math.cos(z) + Math.sin(z) * Math.cos(x);
        
        // Calculate gradient for tangent direction
        double dGdx = Math.cos(x) * Math.cos(y) + Math.cos(x) * Math.cos(z);
        double dGdy = -Math.sin(x) * Math.sin(y) + Math.cos(y) * Math.cos(z);
        
        // Perpendicular to gradient gives contour direction
        double contourAngle = Math.atan2(-dGdx, dGdy);
        
        // Add some variation
        float angle = (float)Math.toDegrees(contourAngle + Math.sin(x * y * 10) * 10);
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
