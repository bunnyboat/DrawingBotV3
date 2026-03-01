package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchCelticBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public float knotScale = 0.015f; // Scale of celtic knot pattern

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double x = (context.getX() - cx) * knotScale;
        double y = (context.getY() - cy) * knotScale;
        
        // Celtic knot pattern: based on trigonometric weave
        // Creates interlacing loop pattern
        double sin2x = Math.sin(2 * x);
        double sin2y = Math.sin(2 * y);
        double cos2x = Math.cos(2 * x);
        double cos2y = Math.cos(2 * y);
        
        // Calculate gradient of the knot surface
        double dKdx = 2 * cos2x * sin2y;
        double dKdy = 2 * sin2x * cos2y;
        
        // Perpendicular to gradient gives contour direction
        double knotAngle = Math.atan2(-dKdx, dKdy);
        
        // Add weave effect
        double weave = Math.sin(x * 10) * Math.cos(y * 10);
        
        float angle = (float)Math.toDegrees(knotAngle + weave * 0.3);
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
