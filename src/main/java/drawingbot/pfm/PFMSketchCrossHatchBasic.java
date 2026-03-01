package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchCrossHatchBasic extends AbstractSketchPFM {

    public float scale = 15.0f;

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cellX = (int)(context.getX() / scale);
        int cellY = (int)(context.getY() / scale);
        float angle = ((cellX + cellY) % 2 == 0) ? 45f : 135f;
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
