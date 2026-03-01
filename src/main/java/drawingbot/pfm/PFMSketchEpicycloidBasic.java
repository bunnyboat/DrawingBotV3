package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchEpicycloidBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public float R = 100.0f; // Radius of fixed circle
    public float r = 30.0f; // Radius of rolling circle

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double dx = context.getX() - cx;
        double dy = context.getY() - cy;
        double theta = Math.atan2(dy, dx);
        double r_dist = Math.sqrt(dx*dx + dy*dy);
        
        // Epicycloid pattern: rolling circle on outside
        // Parameter k = R/r determines number of cusps
        double k = R / r;
        
        // Calculate epicycloid parameter t from position
        double t = Math.atan2(dy, dx) / (k + 1);
        
        // Calculate epicycloid point
        double epicycloidX = (R + r) * Math.cos(t) - r * Math.cos((R + r) * t / r);
        double epicycloidY = (R + r) * Math.sin(t) - r * Math.sin((R + r) * t / r);
        
        // Calculate tangent angle
        double tangentTheta = Math.atan2(
            (R + r) * Math.sin(t) - r * Math.sin((R + r) * t / r) * (R + r) / r,
            (R + r) * Math.cos(t) + r * Math.sin((R + r) * t / r) * (R + r) / r
        );
        
        // Blend with radial direction
        float angle = (float)Math.toDegrees(tangentTheta * 0.7 + theta * 0.3);
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
