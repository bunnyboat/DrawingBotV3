package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchTorusKnotBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public int p = 2; // Torus knot winding parameter p
    public int q = 3; // Torus knot winding parameter q

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double x = context.getX() - cx;
        double y = context.getY() - cy;
        
        // Torus knot pattern: (p,q) torus knot in 3D projected to 2D
        double r = Math.sqrt(x*x + y*y);
        double theta = Math.atan2(y, x);
        
        // Calculate parameter t based on radius
        double maxRadius = Math.min(pixels.getWidth(), pixels.getHeight()) * 0.45;
        double t = (r / maxRadius) * Math.PI * p + theta * q / p;
        
        // Torus knot formula
        double r_torus = 100 + 50 * Math.cos(q * t);
        double x_knot = r_torus * Math.cos(p * t);
        double y_knot = r_torus * Math.sin(p * t);
        
        // Calculate tangent direction
        double dxdt = -50 * q * Math.sin(q * t) * Math.cos(p * t) - r_torus * p * Math.sin(p * t);
        double dydt = -50 * q * Math.sin(q * t) * Math.sin(p * t) + r_torus * p * Math.cos(p * t);
        
        double knotAngle = Math.atan2(dydt, dxdt);
        
        // Blend with position-based angle
        float angle = (float)Math.toDegrees(knotAngle * 0.7 + theta * 0.3);
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
