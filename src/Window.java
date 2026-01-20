import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Window {

    private RoundFrame frame;

    public void init() {
        this.frame = new RoundFrame(Const.BACKGROUND_COLOR);
        frame.setTitle("Random LeetCode Question");
        frame.setSize(300, 300);
        createTitle();
        CreateButton();
        frame.setVisible(true);
    }

    private void createTitle() {
        JPanel titlePanel = new JPanel();
        JLabel title = new JLabel("点击按钮来一题");
        title.setFont(new Font("微软雅黑", Font.BOLD, 30));
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setForeground(Const.TITLE_COLOR);
        titlePanel.setBounds(0, 50, 300, 50);
        titlePanel.setOpaque(false);
        titlePanel.add(title);
        frame.add(titlePanel);
    }

    public void CreateButton() {
        RoundPanel buttonPanel = new RoundPanel(20, Const.MENU_BG);
        buttonPanel.setLayout(null);
        JLabel button = new JLabel("来一题");
        button.setFont(new Font("微软雅黑", Font.BOLD, 20));
        button.setForeground(Const.TITLE_COLOR);
        button.setBounds(70, 25, 100, 50);
        buttonPanel.add(button);
        buttonPanel.setBounds(50, 150, 200, 100);
        buttonPanel.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                buttonPanel.setBgColor(Const.MENU_BG.darker());
                buttonPanel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                buttonPanel.repaint();

            }
            @Override
            public void mouseExited(MouseEvent e) {
                buttonPanel.setBgColor(Const.MENU_BG);
                buttonPanel.setCursor(Cursor.getDefaultCursor());
                buttonPanel.repaint();
            }
            @Override
            public void mouseClicked(MouseEvent e) {
                LCQGetter.getQuestion();
            }
        });
        frame.add(buttonPanel);
    }
}