package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchRippleBasic extends AbstractSketchPFM {

    public float startAngle = 0;
    public float scale = 8.0f;
    public float frequency = 2.0f;

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        double dist = Math.sqrt(context.getX() * context.getX() + context.getY() * context.getY());
        float angle = startAngle + (float)Math.toDegrees(Math.sin(dist / scale * frequency));
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
