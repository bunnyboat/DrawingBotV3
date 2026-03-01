package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchTargetBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public float ringSpacing = 25.0f; // Spacing between target rings

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double dx = context.getX() - cx;
        double dy = context.getY() - cy;
        double theta = Math.atan2(dy, dx);
        double r = Math.sqrt(dx*dx + dy*dy);
        
        // Target/bullseye pattern: concentric rings
        // Lines follow the tangent of the rings (perpendicular to radius)
        double ringIndex = Math.round(r / ringSpacing);
        double ringRadius = ringIndex * ringSpacing;
        
        // Calculate how close we are to a ring center
        double distFromRing = r - ringRadius;
        double ringInfluence = Math.cos(distFromRing / ringSpacing * Math.PI);
        
        // Blend between tangent (concentric) and radial based on ring proximity
        double concentricAngle = theta + Math.PI / 2;
        double radialAngle = theta;
        
        double finalAngle = concentricAngle * Math.abs(ringInfluence) + radialAngle * (1 - Math.abs(ringInfluence));
        float angle = (float)Math.toDegrees(finalAngle);
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
