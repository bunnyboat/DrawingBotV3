package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchStarburstBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public int points = 8; // Number of star points

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double dx = context.getX() - cx;
        double dy = context.getY() - cy;
        double theta = Math.atan2(dy, dx);
        double r = Math.sqrt(dx*dx + dy*dy);
        
        // Starburst pattern: explosive radial with varying point lengths
        // Calculate which star point we're near
        double pointAngle = 2 * Math.PI / points;
        double normalizedTheta = Math.floor(theta / pointAngle) * pointAngle;
        
        // Distance from the star point ray
        double distFromRay = Math.abs(theta - normalizedTheta);
        
        // Star point influence (peaks at center of each ray)
        double pointInfluence = Math.cos(distFromRay * points);
        
        // Add secondary burst pattern
        double secondaryPoints = points * 2;
        double secondaryAngle = 2 * Math.PI / secondaryPoints;
        double secondaryNormTheta = Math.floor(theta / secondaryAngle) * secondaryAngle;
        double secondaryDist = Math.abs(theta - secondaryNormTheta);
        double secondaryInfluence = Math.cos(secondaryDist * secondaryPoints) * 0.5;
        
        // Combine influences
        float angle;
        if (pointInfluence > secondaryInfluence) {
            // Near main point - follow radial
            angle = (float)Math.toDegrees(theta);
        } else {
            // In between - follow secondary pattern
            angle = (float)Math.toDegrees(theta + Math.PI / 2);
        }
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
