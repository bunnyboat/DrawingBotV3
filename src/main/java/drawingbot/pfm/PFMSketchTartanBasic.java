package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchTartanBasic extends AbstractSketchPFM {

    public float startAngle = 0;
    public float scale = 15.0f;

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        float sinX = (float)Math.sin(Math.toRadians(context.getX() / scale * 360));
        float cosY = (float)Math.cos(Math.toRadians(context.getY() / scale * 360));
        float angle = startAngle + (float)Math.toDegrees(Math.atan2(sinX, cosY));
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
