package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchTurbulenceBasic extends AbstractSketchPFM {

    public float startAngle = 0;
    public float scale = 7.0f;

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        float angle = startAngle + (float)Math.toDegrees(
            Math.sin(Math.toRadians(context.getX() / scale * 360)) *
            Math.sin(Math.toRadians(context.getY() / scale * 360)) +
            Math.cos(Math.toRadians((context.getX() + context.getY()) / scale * 360))
        );
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
