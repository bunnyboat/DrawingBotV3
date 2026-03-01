package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchDiamondGridBasic extends AbstractSketchPFM {

    public float gridSpacing = 35.0f; // Spacing between diamond cells

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        double x = context.getX();
        double y = context.getY();
        
        // Diamond grid pattern: rotated square grid
        // Transform to diamond coordinates
        double diagX = (x + y) / gridSpacing;
        double diagY = (x - y) / gridSpacing;
        
        // Find nearest diamond center
        double nearestDiagX = Math.round(diagX);
        double nearestDiagY = Math.round(diagY);
        
        // Calculate diamond center in original coordinates
        double diamondCenterX = (nearestDiagX + nearestDiagY) * gridSpacing / 2;
        double diamondCenterY = (nearestDiagX - nearestDiagY) * gridSpacing / 2;
        
        // Direction from diamond center
        double dx = x - diamondCenterX;
        double dy = y - diamondCenterY;
        double dist = Math.sqrt(dx*dx + dy*dy);
        
        // Diamond edge proximity
        double edgeDist = gridSpacing * 0.5;
        
        float angle;
        if (dist > edgeDist * 0.7) {
            // Near edge - follow diamond edge (45 degrees)
            double edgeAngle = Math.atan2(dy, dx);
            // Snap to 45 degree increments
            angle = (float)Math.toDegrees(Math.round(edgeAngle / (Math.PI / 4)) * (Math.PI / 4));
        } else {
            // Near center - follow slight curve
            angle = (float)Math.toDegrees(Math.atan2(dy, dx) + Math.sin(dist * 0.1) * 20);
        }
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
