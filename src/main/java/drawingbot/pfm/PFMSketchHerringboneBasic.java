package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchHerringboneBasic extends AbstractSketchPFM {

    public float startAngle = 45;
    public float scale = 12.0f;

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        float angle = startAngle + (float)Math.toDegrees(Math.sin(Math.toRadians(context.getX()/scale)) * Math.cos(Math.toRadians(context.getY()/scale)) * Math.PI);
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
