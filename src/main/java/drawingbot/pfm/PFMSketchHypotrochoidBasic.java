package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchHypotrochoidBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public float R = 80.0f; // Radius of fixed circle
    public float r = 20.0f; // Radius of rolling circle
    public float d = 40.0f; // Distance from center of rolling circle

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double dx = context.getX() - cx;
        double dy = context.getY() - cy;
        double theta = Math.atan2(dy, dx);
        double r_dist = Math.sqrt(dx*dx + dy*dy);
        
        // Hypotrochoid pattern: rolling circle on inside (spirograph)
        // Parameter t from angle
        double k = R / r;
        
        // Find parameter t that gives this position
        double t = theta / (k - 1);
        
        // Calculate hypotrochoid derivative for tangent
        double dxdt = r * Math.sin((k - 1) * t) - d * Math.sin((k - 1) * t) * (k - 1);
        double dydt = -r * Math.cos((k - 1) * t) + d * Math.cos((k - 1) * t) * (k - 1);
        
        double tangentTheta = Math.atan2(dydt, dxdt);
        
        // Blend with radial pattern
        float angle = (float)Math.toDegrees(tangentTheta * 0.6 + theta * 0.4 + Math.sin(t * 3) * 15);
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
