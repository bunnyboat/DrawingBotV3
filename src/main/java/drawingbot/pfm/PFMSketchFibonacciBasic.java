package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchFibonacciBasic extends AbstractSketchPFM {

    public float centreXScale = 0.5f;
    public float centreYScale = 0.5f;
    public float goldenAngle = 137.508f;

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        int cx = (int)(pixels.getWidth() * centreXScale);
        int cy = (int)(pixels.getHeight() * centreYScale);
        double dist = Math.sqrt(Math.pow(context.getX()-cx,2) + Math.pow(context.getY()-cy,2));
        float angle = (float)(dist * goldenAngle / 100.0) % 360f;
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
