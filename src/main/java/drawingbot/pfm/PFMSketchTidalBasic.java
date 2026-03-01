package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchTidalBasic extends AbstractSketchPFM {

    public float startAngle = 0;
    public float scaleX = 12.0f;
    public float scaleY = 6.0f;

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        float angle = startAngle + (float)Math.toDegrees(
            Math.sin(Math.toRadians(context.getX() / scaleX * 360)) +
            Math.sin(Math.toRadians(context.getY() / scaleY * 360) * 0.5)
        );
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
