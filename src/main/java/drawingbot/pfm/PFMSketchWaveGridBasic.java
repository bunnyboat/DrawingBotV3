package drawingbot.pfm;

import drawingbot.api.IPixelData;

public class PFMSketchWaveGridBasic extends AbstractSketchPFM {

    public float waveFreqX = 0.03f; // Wave frequency X
    public float waveFreqY = 0.03f; // Wave frequency Y
    public float waveAmp = 30.0f; // Wave amplitude

    @Override
    public void nextPathFindingResult(PathFindingContext context, IPixelData pixels) {
        double x = context.getX();
        double y = context.getY();
        
        // Wave grid pattern: interference of waves in X and Y
        // Create a grid of wave peaks and troughs
        double waveX = Math.sin(x * waveFreqX) * waveAmp;
        double waveY = Math.sin(y * waveFreqY) * waveAmp;
        
        // Combined wave field
        double waveField = waveX + waveY;
        
        // Calculate gradient of wave field
        double dWdx = Math.cos(x * waveFreqX) * waveFreqX * waveAmp;
        double dWdy = Math.cos(y * waveFreqY) * waveFreqY * waveAmp;
        
        // Perpendicular to gradient gives wave contour direction
        double waveAngle = Math.atan2(-dWdx, dWdy);
        
        // Add interference variation
        double interference = Math.sin(x * waveFreqX * 2) * Math.cos(y * waveFreqY * 2);
        
        float angle = (float)Math.toDegrees(waveAngle + interference * 15);
        
        int nextLineLength = tools.randomInt(minLineLength, maxLineLength);
        float avgDarkness = tools.findDarkestLine(pixels, context.getX(), context.getY(), minLineLength, nextLineLength, lineTests, angle, 360.0F, false, context.getDstPosition());
        context.setResult(context.getDstPosition(), avgDarkness);
    }
}
