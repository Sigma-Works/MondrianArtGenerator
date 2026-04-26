import java.util.*;
import java.awt.*;

public class Mondrian {

    public static void paintBasicMondrian(Color[][] pixels) {
        if (pixels == null) {
            throw new IllegalArgumentException();
        }
        if (pixels.length < 300 || pixels[0].length < 300) {
            throw new IllegalArgumentException();
        }
        paintBasicMondrian(pixels, 0, pixels[0].length, 0, pixels.length);

    }

    private static void paintBasicMondrian(Color[][] pixels, int startX, int endX, int startY, int endY) {
        Random rand = new Random();
        if ((endY-startY)<(pixels.length/4) && (endX-startX)<(pixels[0].length/4)) {
            fill(pixels, startX, endX, startY, endY);
        }
        else if((endY-startY)>= pixels.length/4 && (endX - startX)>= pixels[0].length/4) {
            int rowBisector = rand.nextInt(Math.abs(endX-startX-20)) + (startX+10);
            int colBisector = rand.nextInt(Math.abs(endY-startY-20)) + (startY+10);

            paintBasicMondrian(pixels, startX, rowBisector, startY, colBisector);
            paintBasicMondrian(pixels, rowBisector, endX, colBisector, endY);
            paintBasicMondrian(pixels, startX, rowBisector, colBisector, endY);
            paintBasicMondrian(pixels, rowBisector, endX, startY, colBisector);

        }
        else if((endY-startY)>= pixels.length/4) {
            int colBisector = rand.nextInt(Math.abs(endY-startY-20)) + (startY+10);
            paintBasicMondrian(pixels, startX, endX, startY, colBisector);
            paintBasicMondrian(pixels, startX, endX, colBisector, endY);
        }

        else if((endX - startX)>= pixels[0].length/4) {
            int rowBisector = rand.nextInt(Math.abs(endX-startX-20)) + (startX+10);
            paintBasicMondrian(pixels, startX, rowBisector, startY, endY);
            paintBasicMondrian(pixels, rowBisector, endX, startY, endY);

        }

    }

    public void paintComplexMondrian(Color[][] pixels) {
        Random rand = new Random();
        if (pixels == null) {
            throw new IllegalArgumentException();
        }
        if (pixels.length < 300 || pixels[0].length < 300) {
            throw new IllegalArgumentException();
        }
        paintComplexMondrian(pixels, 0, pixels[0].length, 0, pixels.length);

    }
    
    private void paintComplexMondrian(Color[][] pixels, int startX, int endX, int startY, int endY) {
        Random rand = new Random();
        if ((endY-startY)<(pixels.length/4) && (endX-startX)<(pixels[0].length/4)) {
            int random = rand.nextInt(Math.abs(0) + 100);
            if (random % 2 == 0) {
                fill(pixels, startX, endX, startY, endY);
            }
            else if (random % 2 != 0) {
                fillComplex(pixels, startX, endX, startY, endY);
            }
        }
        else if((endY-startY)>= pixels.length/4 && (endX - startX)>= pixels[0].length/4) {
            int rowBisector = rand.nextInt(Math.abs(endX-startX-20)) + (startX+10);
            int colBisector = rand.nextInt(Math.abs(endY-startY-20)) + (startY+10);

            paintComplexMondrian(pixels, startX, rowBisector, startY, colBisector);
            paintComplexMondrian(pixels, rowBisector, endX, colBisector, endY);
            paintComplexMondrian(pixels, startX, rowBisector, colBisector, endY);
            paintComplexMondrian(pixels, rowBisector, endX, startY, colBisector);

        }
        else if((endY-startY)>= pixels.length/4) {
            int colBisector = rand.nextInt(Math.abs(endY-startY-20)) + (startY+10);
            paintComplexMondrian(pixels, startX, endX, startY, colBisector);
            paintComplexMondrian(pixels, startX, endX, colBisector, endY);
        }

        else if((endX - startX)>= pixels[0].length/4) {
            int rowBisector = rand.nextInt(Math.abs(endX-startX-20)) + (startX+10);
            paintComplexMondrian(pixels, startX, rowBisector, startY, endY);
            paintComplexMondrian(pixels, rowBisector, endX, startY, endY);

        }
    
    }

    public static void fill(Color[][] pixels, int x1, int x2, int y1, int y2) {
        Random rand = new Random();
        Color white = Color.WHITE;
        Color yellow = Color.YELLOW;
        Color cyan = Color.CYAN;
        Color red = Color.RED;
        Color magenta = Color.MAGENTA;
        Color pink = Color.PINK;
        Color orange = Color.ORANGE;
        Color[] colors = {magenta, pink, orange, yellow, cyan, red};
        int index = rand.nextInt(Math.abs((0) + 4));

        for (int row = (y1+1); row < (y2-1); row++) {
            for (int col = (x1+1); col < (x2-1); col++) {
                pixels[row][col] = colors[index];
            }

        }
    }

    public static void fillComplex(Color[][] pixels, int x1, int x2, int y1, int y2) {
        Random rand = new Random();
        Color white = Color.WHITE;
        Color yellow = Color.YELLOW;
        Color cyan = Color.CYAN;
        Color red = Color.RED;
        Color green = Color.GREEN;
        Color magenta = Color.MAGENTA;
        Color pink = Color.PINK;
        Color orange = Color.ORANGE;
        Color[] colors = {yellow, cyan, red, green, magenta, pink, orange};
        int index = rand.nextInt(Math.abs((0) + colors.length));
        int slope = (y2-y1)/(x2-x1);
        int tempX2 = x2;

        for (int row = (y1+1); row < (y2-1); row++) {
            for (int col = (x1+1); col < (x2-1); col++) {
                pixels[row][col] = colors[index];
            }
            x2-=slope;
        }

        int newIndex = rand.nextInt(Math.abs((0) + colors.length));

        for (int row = (y1+1); row < (y2-1); row++) {
            for (int col = (x1+1); col < (tempX2-1); col++) {
                if (pixels[row][col].equals(Color.BLACK)) {
                    pixels[row][col] = colors[newIndex];
                }
            }
        }

    }
          
}
