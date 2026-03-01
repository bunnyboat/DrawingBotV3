package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchMoireBasic extends AbstractSketchPFM {

    public float startAngle = 0;
    public float scale1 = 7.0f;
    public float scale2 = 11.0f;

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        float a1 = (float)Math.sin(Math.toRadians(context.getX() / scale1 * 360));
        float a2 = (float)Math.sin(Math.toRadians(context.getY() / scale2 * 360));
        float angle = startAngle + (float)Math.toDegrees(a1 + a2);
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
