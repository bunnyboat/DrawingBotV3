package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchWebBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public int radialLines = 8; // Number of radial web lines
    public float ringSpacing = 30.0f; // Spacing between concentric rings

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double dx = context.getX() - cx;
        double dy = context.getY() - cy;
        double theta = Math.atan2(dy, dx);
        double r = Math.sqrt(dx*dx + dy*dy);
        
        // Spider web pattern: combines radial spokes and concentric rings
        // Radial: snap to nearest spoke angle
        // Concentric: follow ring direction
        double ringIndex = Math.round(r / ringSpacing);
        double ringRadius = ringIndex * ringSpacing;
        
        // Blend between radial (along spokes) and concentric (tangent to rings)
        double blendFactor = Math.sin(r / ringSpacing * Math.PI);
        double radialAngle = Math.round(theta * radialLines / (2 * Math.PI)) * (2 * Math.PI / radialLines);
        double concentricAngle = theta + Math.PI / 2;
        
        double finalAngle = radialAngle * (1 - blendFactor) + concentricAngle * blendFactor;
        float angle = (float)Math.toDegrees(finalAngle);
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
