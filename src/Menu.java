import javax.swing.*;
import java.awt.*;
import javax.swing.border.*;
import java.awt.event.*;
import java.awt.AlphaComposite;


public class Menu {
    public static JPopupMenu getMenu() {
        JPopupMenu menu = new JPopupMenu();
        menu.setLightWeightPopupEnabled(false);
        menu.setBackground(Const.INVISIBLE_COLOR);
        menu.setOpaque(false);
        menu.setBorderPainted(false);
        menu.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));
        menu.setUI(new javax.swing.plaf.basic.BasicPopupMenuUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                try {
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setBackground(Const.INVISIBLE_COLOR);
                    g2.setComposite(AlphaComposite.SrcOver);
                    g2.setColor(Const.MENU_BG);
                    g2.fillRect(0, 0, c.getWidth() , c.getHeight());
                } finally {
                    g2.dispose();
                }
            }
        });
        return menu;
    }

    public static void setMenuItemStyle(JMenuItem item) {
        item.setOpaque(false);
        item.setBorderPainted(false);
        item.setBackground(Const.MENU_BG);
        item.setFont(Const.MENU_FONT);
        item.setForeground(Const.MENU_TEXT_COLOR);
        item.setMargin(new Insets(5, 0, 5, 0));
        item.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                item.setBackground(Const.MENU_HOVER_COLOR);
                item.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                item.setBackground(Const.MENU_BG);
                item.repaint();
            }
        });
    }
}
