package ej2;

import java.awt.*;

public class AdapterGraphics implements Panel {
    private Graphics2D graphics;

    public AdapterGraphics(Graphics2D graphics) {
        this.graphics = graphics;
    }


    @Override
    public void pintarCirculo(int x, int y, int width, int height) {
        graphics.drawOval(x, y, width, height);
    }

    @Override
    public void pintarLinea(int x, int y, int x2, int y2) {
        graphics.drawLine(x, y, x2, y2);
    }

    @Override
    public void pintarTexto(String str, int x, int y) {
        graphics.drawString(str, x, y);
    }
}
