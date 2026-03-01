package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchVortexBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public float twist = 0.05f;

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double dx = context.getX() - cx;
        double dy = context.getY() - cy;
        double dist = Math.sqrt(dx*dx + dy*dy);
        float angle = (float)Math.toDegrees(Math.atan2(dy, dx)) + (float)(dist * twist);
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
