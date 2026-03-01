package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchLissajousBasic extends AbstractSketchPFM {

    public float startAngle = 0;
    public float freqX = 3.0f;
    public float freqY = 2.0f;
    public float scale = 10.0f;

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        float angle = startAngle + (float)Math.toDegrees(
            Math.sin(Math.toRadians(context.getX() / scale * freqX * 360)) *
            Math.cos(Math.toRadians(context.getY() / scale * freqY * 360))
        );
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
