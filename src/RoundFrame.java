import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.RoundRectangle2D;

public class RoundFrame extends JFrame {
    private static Color backGroundColor;

    private JPopupMenu menu;

    public RoundFrame(Color backGroundColor) {
        super();
        setUndecorated(true);
        setResizable(false);
        setLayout(null);
        setLocationRelativeTo(null);
        setBackground(Const.INVISIBLE_COLOR);
        setOpacity(1.0f);
        RoundFrame.backGroundColor = backGroundColor;
        addDragListeners(this);
        initMenu();
    }

    @Override
    public void paint(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Shape shape = new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20);
        g2d.setColor(backGroundColor);
        g2d.fill(shape);
        g2d.setClip(shape);
        super.paintComponents(g);
    }

    private void addDragListeners(RoundFrame frame) {
        final Point[] point = new Point[1];
        frame.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                point[0] = e.getPoint();
                frame.getRootPane().putClientProperty("dragging", true);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                frame.getRootPane().putClientProperty("dragging", false);
                if (SwingUtilities.isRightMouseButton(e)){
                    menu.show(frame, e.getX(), e.getY());
                }
            }
        });

        frame.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (point[0] != null) {
                    int thisX = frame.getLocation().x;
                    int thisY = frame.getLocation().y;

                    int xMoved = e.getXOnScreen() - point[0].x - thisX;
                    int yMoved = e.getYOnScreen() - point[0].y - thisY;

                    int X = thisX + xMoved;
                    int Y = thisY + yMoved;

                    frame.setLocation(X, Y);
                }
            }
        });
    }

    private void initMenu(){
        menu = Menu.getMenu();
        JMenuItem closeItem = new JMenuItem("退出应用");
        Menu.setMenuItemStyle(closeItem);
        closeItem.addActionListener(e -> System.exit(0));
        menu.add(closeItem);
    }
}
