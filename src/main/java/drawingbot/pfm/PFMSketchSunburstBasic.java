package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchSunburstBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public int rays = 12; // Number of sunburst rays

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double dx = context.getX() - cx;
        double dy = context.getY() - cy;
        double theta = Math.atan2(dy, dx);
        double r = Math.sqrt(dx*dx + dy*dy);
        
        // Sunburst pattern: radial rays emanating from center
        // Creates alternating light and dark rays
        double rayAngle = 2 * Math.PI / rays;
        double normalizedTheta = Math.floor(theta / rayAngle) * rayAngle;
        
        // Calculate distance from ray center
        double distFromRay = Math.abs(theta - normalizedTheta);
        
        // Alternate between radial and tangential based on ray proximity
        float angle;
        if (distFromRay < rayAngle * 0.25) {
            // Near ray center - follow radial direction
            angle = (float)Math.toDegrees(theta);
        } else {
            // Between rays - follow tangential direction
            angle = (float)Math.toDegrees(theta + Math.PI / 2);
        }
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
