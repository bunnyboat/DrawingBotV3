package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchHexagonalBasic extends AbstractSketchPFM {

    public float startAngle = 0;
    public float scale = 20.0f;

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        double q = (2.0/3.0 * context.getX()) / scale;
        double r = (-1.0/3.0 * context.getX() + Math.sqrt(3)/3.0 * context.getY()) / scale;
        float angle = startAngle + (float)(Math.round(q + r) * 60.0);
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
