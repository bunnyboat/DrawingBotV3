package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchButterflyBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public float wingScale = 1.0f; // Scale of butterfly wings

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double dx = context.getX() - cx;
        double dy = context.getY() - cy;
        double theta = Math.atan2(dy, dx);
        double r = Math.sqrt(dx*dx + dy*dy);
        
        // Butterfly curve pattern: uses trigonometric functions to create wing shapes
        // Based on the transcendental butterfly curve
        double maxRadius = Math.min(pixels.getWidth(), pixels.getHeight()) * 0.45 * wingScale;
        double normalizedR = r / maxRadius;
        
        // Butterfly wing pattern
        double butterflyR = Math.exp(Math.cos(theta)) - 2 * Math.cos(4 * theta) + Math.pow(Math.sin(theta / 12), 5);
        
        // Normalize and apply
        double angleOffset = butterflyR * 0.3;
        float angle = (float)Math.toDegrees(theta + angleOffset * Math.sin(normalizedR * Math.PI * 2));
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
