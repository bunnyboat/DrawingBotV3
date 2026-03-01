package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchCheckerboardBasic extends AbstractSketchPFM {

    public float startAngle = 0;
    public float scale = 20.0f;

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cellX = (int)(context.getX() / scale);
        int cellY = (int)(context.getY() / scale);
        float angle = startAngle + ((cellX + cellY) % 2 == 0 ? 0f : 90f);
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
