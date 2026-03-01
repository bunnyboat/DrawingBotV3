package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchFlowerBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public int petals = 6; // Number of flower petals

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double dx = context.getX() - cx;
        double dy = context.getY() - cy;
        double theta = Math.atan2(dy, dx);
        
        // Flower/petal pattern using sin(n*theta) for petal shapes
        // Creates flower-like petals radiating from center
        float angle = (float)Math.toDegrees(theta + Math.sin(petals * theta) * 45.0);
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
