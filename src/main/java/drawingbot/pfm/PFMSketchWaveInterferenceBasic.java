package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchWaveInterferenceBasic extends AbstractSketchPFM {

    public float startAngle = 0;
    public float scale = 9.0f;
    public float angle1 = 30.0f;
    public float angle2 = 60.0f;

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        double w1 = Math.sin(Math.toRadians(context.getX() * Math.cos(Math.toRadians(angle1)) + context.getY() * Math.sin(Math.toRadians(angle1))) / scale * 360);
        double w2 = Math.sin(Math.toRadians(context.getX() * Math.cos(Math.toRadians(angle2)) + context.getY() * Math.sin(Math.toRadians(angle2))) / scale * 360);
        float angle = startAngle + (float)Math.toDegrees(w1 + w2);
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
