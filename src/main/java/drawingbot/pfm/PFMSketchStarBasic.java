package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchStarBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public int arms = 5; // Number of star arms

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double dx = context.getX() - cx;
        double dy = context.getY() - cy;
        double theta = Math.atan2(dy, dx);
        
        // Star pattern using sin(n*theta) with integer multiplier for arms
        // This creates a star-like radial symmetry with multiple points
        double starAngle = arms * theta;
        float angle = (float)Math.toDegrees(theta + Math.sin(starAngle) * 0.5);
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
