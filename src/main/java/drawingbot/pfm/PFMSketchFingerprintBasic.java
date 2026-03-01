package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchFingerprintBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public float ridgeSpacing = 8.0f; // Spacing between fingerprint ridges

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double dx = context.getX() - cx;
        double dy = context.getY() - cy;
        double theta = Math.atan2(dy, dx);
        double r = Math.sqrt(dx*dx + dy*dy);
        
        // Fingerprint pattern: concentric whorls with core
        // Calculate distance from center
        double coreRadius = 30;
        
        // Ridge spacing varies with radius
        double localSpacing = ridgeSpacing * (1 + r / 200);
        
        // Calculate ridge index
        double ridgeIndex = r / localSpacing;
        
        // Ridge angle follows whorl pattern
        double ridgeAngle = ridgeIndex * Math.PI;
        
        // Core creates a twist
        double coreInfluence = Math.exp(-r / coreRadius);
        double coreAngle = theta * 3 * coreInfluence;
        
        // Combine whorl and core
        double finalAngle = ridgeAngle + coreAngle;
        
        float angle = (float)Math.toDegrees(finalAngle);
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
