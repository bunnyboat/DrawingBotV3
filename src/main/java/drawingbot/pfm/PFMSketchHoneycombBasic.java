package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchHoneycombBasic extends AbstractSketchPFM {

    public float cellSize = 30.0f; // Size of honeycomb cells

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        double x = context.getX();
        double y = context.getY();
        
        // Honeycomb hexagonal grid pattern
        // Convert to axial hexagonal coordinates
        double hexHeight = cellSize;
        double hexWidth = Math.sqrt(3) * cellSize;
        
        // Axial coordinates
        double q = (Math.sqrt(3)/3 * x - 1/3 * y) / cellSize;
        double r = (2/3 * y) / cellSize;
        
        // Round to nearest hex
        double[] rounded = hexRound(q, r);
        double sq = rounded[0];
        double sr = rounded[1];
        
        // Calculate distance to hex center
        double hexCenterX = hexWidth * (sq + sr/2);
        double hexCenterY = hexHeight * (3/4 * sr);
        
        double dx = x - hexCenterX;
        double dy = y - hexCenterY;
        double hexTheta = Math.atan2(dy, dx);
        
        // Edge direction follows hex edges (multiples of 60 degrees)
        double edgeAngle = Math.round(hexTheta / (Math.PI / 3)) * (Math.PI / 3);
        
        float angle = (float)Math.toDegrees(edgeAngle);
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
    
    private double[] hexRound(double q, double r) {
        double s = -q - r;
        int qi = (int)Math.round(q);
        int ri = (int)Math.round(r);
        int si = (int)Math.round(s);
        
        double q_diff = Math.abs(qi - q);
        double r_diff = Math.abs(ri - r);
        double s_diff = Math.abs(si - s);
        
        if (q_diff > r_diff && q_diff > s_diff) {
            qi = -ri - si;
        } else if (r_diff > s_diff) {
            ri = -qi - si;
        }
        
        return new double[]{qi, ri};
    }
}
