package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchPhyllotaxisBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public float divergence = 137.5f; // Golden angle in degrees
    public float scale = 5.0f; // Scaling factor for spiral

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double dx = context.getX() - cx;
        double dy = context.getY() - cy;
        double theta = Math.atan2(dy, dx);
        double r = Math.sqrt(dx*dx + dy*dy);
        
        // Phyllotaxis pattern: based on golden angle spirals (sunflower pattern)
        // Calculate spiral index from radius
        double c = scale;
        double n = (r * r) / (c * c); // Number of spirals
        
        // Calculate expected angle based on phyllotaxis
        double phylloTheta = Math.toRadians(divergence) * n;
        
        // Calculate angle difference
        double angleDiff = theta - (phylloTheta % (2 * Math.PI));
        
        // Create flowing pattern following the spiral
        float angle = (float)Math.toDegrees(theta + Math.sin(angleDiff * 3) * 30.0);
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
