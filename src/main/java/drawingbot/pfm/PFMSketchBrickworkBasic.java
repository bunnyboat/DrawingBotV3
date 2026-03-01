package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchBrickworkBasic extends AbstractSketchPFM {

    public float startAngle = 0;
    public float brickWidth = 30.0f;
    public float brickHeight = 15.0f;

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int row = (int)(context.getY() / brickHeight);
        float offsetX = (row % 2 == 0) ? 0 : brickWidth / 2f;
        int col = (int)((context.getX() + offsetX) / brickWidth);
        float angle = startAngle + (col % 2 == 0 ? 0f : 90f);
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
