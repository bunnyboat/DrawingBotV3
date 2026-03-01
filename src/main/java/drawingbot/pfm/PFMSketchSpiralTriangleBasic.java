package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchSpiralTriangleBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public float spiralTightness = 0.2f; // Tightness of spiral
    public int sides = 3; // Number of triangle sides

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double dx = context.getX() - cx;
        double dy = context.getY() - cy;
        double theta = Math.atan2(dy, dx);
        double r = Math.sqrt(dx*dx + dy*dy);
        
        // Spiral triangle pattern: rotating triangle spiral
        // Each rotation creates a triangle edge
        double spiralAngle = r * spiralTightness;
        double triangleAngle = theta - spiralAngle;
        
        // Snap to triangle edge
        double edgeAngle = Math.PI * 2 / sides;
        double normalizedAngle = Math.floor(triangleAngle / edgeAngle) * edgeAngle;
        
        // Calculate distance from the edge
        double angleDiff = Math.abs(triangleAngle - normalizedAngle);
        
        float angle;
        if (angleDiff < edgeAngle * 0.2) {
            // Near edge - follow edge
            angle = (float)Math.toDegrees(normalizedAngle + Math.PI / 2);
        } else {
            // Between edges - spiral inward
            angle = (float)Math.toDegrees(theta + spiralAngle * 0.5);
        }
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
