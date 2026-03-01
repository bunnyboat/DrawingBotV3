package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchKaleidoscopeBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public int symmetry = 6; // Number of kaleidoscope mirror segments

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double dx = context.getX() - cx;
        double dy = context.getY() - cy;
        double theta = Math.atan2(dy, dx);
        double r = Math.sqrt(dx*dx + dy*dy);
        
        // Kaleidoscope pattern: mirror symmetric segments
        // Reflect angle into base symmetry sector
        double segmentAngle = 2 * Math.PI / symmetry;
        double normalizedTheta = Math.abs(theta % segmentAngle);
        if (normalizedTheta > segmentAngle / 2) {
            normalizedTheta = segmentAngle - normalizedTheta;
        }
        
        // Apply kaleidoscope effect - alternating patterns
        double kaleidoAngle = normalizedTheta + Math.floor(theta / segmentAngle) * segmentAngle;
        
        // Create symmetric angular variation
        float angle = (float)Math.toDegrees(kaleidoAngle + Math.sin(r * 0.05) * 20.0);
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
