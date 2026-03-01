package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchMandalaBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public int layers = 3; // Number of mandala layers
    public float layerScale = 0.3f; // Scale factor between layers

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double dx = context.getX() - cx;
        double dy = context.getY() - cy;
        double theta = Math.atan2(dy, dx);
        double r = Math.sqrt(dx*dx + dy*dy);
        
        // Mandala pattern: layered radial symmetry with multiple petals per layer
        // Different layers have different numbers of petals
        double maxRadius = Math.min(pixels.getWidth(), pixels.getHeight()) * 0.45;
        double layerRatio = r / maxRadius;
        int petalsAtLayer = (int)(layers + layerRatio * layers * 2);
        
        // Create flowing petal pattern
        float angle = (float)Math.toDegrees(theta + Math.sin(petalsAtLayer * theta) * (0.3 + layerRatio * 0.5));
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
