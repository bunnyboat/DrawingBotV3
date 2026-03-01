package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchScalesBasic extends AbstractSketchPFM {

    public float scaleSize = 25.0f; // Size of fish scales

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        double x = context.getX();
        double y = context.getY();
        
        // Fish scale pattern: overlapping circular scales
        // Row offset for alternating pattern
        double rowHeight = scaleSize * 0.866; // sqrt(3)/2
        int row = (int)(y / rowHeight);
        double rowOffset = (row % 2) * scaleSize;
        
        // Find nearest scale center
        double scaleCenterX = Math.round((x - rowOffset) / scaleSize) * scaleSize + rowOffset;
        double scaleCenterY = Math.round(y / rowHeight) * rowHeight;
        
        // Calculate direction from scale center
        double dx = x - scaleCenterX;
        double dy = y - scaleCenterY;
        double dist = Math.sqrt(dx*dx + dy*dy);
        
        // Edge of scale - follow arc
        double scaleEdge = scaleSize * 0.9;
        double edgeProximity = dist / scaleEdge;
        
        // At edge, follow tangent to scale
        // In center, follow radial outward
        float angle;
        if (edgeProximity > 0.7) {
            // Near edge - follow scale contour
            angle = (float)Math.toDegrees(Math.atan2(dy, dx) + Math.PI / 2);
        } else {
            // Near center - follow slight curve
            angle = (float)Math.toDegrees(Math.atan2(dy, dx) + Math.sin(dist * 0.2) * 20);
        }
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
