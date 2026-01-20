import javax.swing.*;
import java.awt.*;

public class RoundPanel extends JPanel {
    private int radius;
    Color bgColor;


    public RoundPanel(int radius, Color bgColor) {
        this.radius = radius;
        this.bgColor = bgColor;
        setOpaque(false);
        setBorder(null);
    }

    public void setBgColor(Color bgColor) {
        this.bgColor = bgColor;
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(bgColor);
        g2d.fillRoundRect(0, 0, getWidth() , getHeight() , radius, radius);

        super.paintComponent(g);
        g2d.dispose();
    }

    @Override
    public boolean isOpaque() {
        return false;
    }
}
