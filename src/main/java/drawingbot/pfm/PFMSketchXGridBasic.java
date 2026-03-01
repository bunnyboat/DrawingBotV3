package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchXGridBasic extends AbstractSketchPFM {

    public float gridSpacing = 40.0f; // Spacing between grid lines

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        double x = context.getX();
        double y = context.getY();
        
        // X-grid diagonal symmetry pattern
        // Creates an X pattern with lines following diagonal grid directions
        // Snap to nearest diagonal in an X-grid pattern
        
        // Calculate position in diagonal grid coordinates
        double diag1 = (x + y) / gridSpacing; // First diagonal direction (/)
        double diag2 = (x - y) / gridSpacing; // Second diagonal direction (\)
        
        // Find nearest diagonal lines
        double nearestDiag1 = Math.round(diag1) * gridSpacing;
        double nearestDiag2 = Math.round(diag2) * gridSpacing;
        
        // Calculate which diagonal we're closer to
        double distToDiag1 = Math.abs((x + y) - nearestDiag1);
        double distToDiag2 = Math.abs((x - y) - nearestDiag2);
        
        // Angle based on which diagonal is closer
        float angle;
        if (distToDiag1 < distToDiag2) {
            // Closer to / diagonal - follow that direction
            angle = 135.0f;
        } else {
            // Closer to \ diagonal - follow that direction
            angle = 45.0f;
        }
        
        // Add some variation based on position
        angle += (float)(Math.sin(x / gridSpacing * Math.PI) * Math.cos(y / gridSpacing * Math.PI) * 15.0);
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
