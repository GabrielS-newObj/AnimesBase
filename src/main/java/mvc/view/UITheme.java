package mvc.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicTabbedPaneUI;
import javax.swing.plaf.basic.BasicTextFieldUI;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public final class UITheme {

    private UITheme() {}

    public static final Color BG = new Color(0xF4F6FB);
    public static final Color CARD = Color.WHITE;
    public static final Color PRIMARY = new Color(0x4F46E5);
    public static final Color PRIMARY_HOVER = new Color(0x4338CA);
    public static final Color SOFT_HOVER = new Color(0xEEF2FF);
    public static final Color DANGER_BG = new Color(0xFEE2E2);
    public static final Color DANGER_HOVER = new Color(0xFECACA);
    public static final Color DANGER_TEXT = new Color(0xB91C1C);
    public static final Color TEXT = new Color(0x1F2937);
    public static final Color MUTED = new Color(0x6B7280);
    public static final Color BORDER = new Color(0xE5E7EB);
    public static final Color CEL_N1 = new Color(0x2BB642);
    public static final Color CEL_N2 = new Color(0x38F45A);
    public static final Color BLACK = new Color(0x090903);

    public static final Font FONT = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_BOLD = FONT.deriveFont(Font.BOLD, 13f);
    public static final Font FONT_TITLE = FONT.deriveFont(Font.BOLD, 22f);
    public static final Font FONT_SMALL = FONT.deriveFont(Font.BOLD, 11f);
    public static final Font FONT_MONO = new Font(Font.MONOSPACED, Font.PLAIN, 13);

    public enum Kind { PRIMARY, SECONDARY, DANGER }

    public static void install() {
        try {
            UIManager.put("control", BG);
            UIManager.put("text", TEXT);
            UIManager.put("nimbusBase", PRIMARY);
            UIManager.put("nimbusFocus", PRIMARY);
            UIManager.put("nimbusSelectionBackground", PRIMARY);
            UIManager.put("defaultFont", FONT);
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
        }
    }

    private static void smooth(Graphics2D g2) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    }

    public static JButton button(String text, Kind kind) {
        final Color bg, hover, fg, line;
        switch (kind) {
            case PRIMARY -> { bg = PRIMARY; hover = PRIMARY_HOVER; fg = Color.WHITE; line = null; }
            case DANGER -> { bg = DANGER_BG; hover = DANGER_HOVER; fg = DANGER_TEXT; line = null; }
            default -> { bg = CARD; hover = SOFT_HOVER; fg = TEXT; line = BORDER; }
        }
        JButton b = new JButton(text) {
            @Override public void updateUI() { setUI(new BasicButtonUI()); }

            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                smooth(g2);
                ButtonModel m = getModel();
                g2.setColor(m.isPressed() ? hover.darker() : m.isRollover() ? hover : bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                if (line != null) {
                    g2.setColor(line);
                    g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setFont(FONT_BOLD);
        b.setForeground(fg);
        b.setOpaque(false);
        b.setContentAreaFilled(false);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setBorder(new EmptyBorder(8, 14, 8, 14));
        b.setRolloverEnabled(true);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private static javax.swing.border.Border fieldBorder(Color c) {
        return BorderFactory.createCompoundBorder(new LineBorder(c, 1, true), new EmptyBorder(6, 10, 6, 10));
    }

    public static JTextField field(int columns) {
        JTextField f = new JTextField(columns) {
            @Override public void updateUI() { setUI(new BasicTextFieldUI()); }
        };
        f.setFont(FONT);
        f.setForeground(TEXT);
        f.setBackground(CARD);
        f.setCaretColor(PRIMARY);
        f.setSelectionColor(new Color(0xC7D2FE));
        f.setSelectedTextColor(TEXT);
        f.setBorder(fieldBorder(BORDER));
        f.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) { f.setBorder(fieldBorder(PRIMARY)); }
            @Override public void focusLost(FocusEvent e) { f.setBorder(fieldBorder(BORDER)); }
        });
        return f;
    }

    public static JTextArea resultArea(int rows, int columns) {
        JTextArea a = new JTextArea(rows, columns);
        a.setEditable(false);
        a.setFont(FONT_MONO);
        a.setForeground(TEXT);
        a.setBackground(CARD);
        a.setBorder(new EmptyBorder(10, 12, 10, 12));
        return a;
    }

    public static JScrollPane scroll(JComponent c) {
        JScrollPane sp = new JScrollPane(c);
        sp.setBorder(new LineBorder(BORDER, 1, true));
        sp.getViewport().setBackground(CARD);
        return sp;
    }

    public static JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_BOLD);
        l.setForeground(MUTED);
        return l;
    }

    public static JLabel cel1(String text){
        JLabel l = new JLabel(text);
        l.setFont(FONT_SMALL);
        l.setForeground(BLACK);
        l.setBackground(CEL_N1);
        l.setOpaque(true);
        l.setHorizontalAlignment(SwingConstants.CENTER);
        l.setVerticalAlignment(SwingConstants.CENTER);
        l.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        Dimension d = l.getPreferredSize();
        l.setPreferredSize(new Dimension(Math.max(100, d.width), Math.max(28, d.height)));
        return l;
    }

    public static JLabel cel2(String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_SMALL);
        l.setForeground(BLACK);
        l.setBackground(CEL_N2);
        l.setOpaque(true);
        l.setHorizontalAlignment(SwingConstants.CENTER);
        l.setVerticalAlignment(SwingConstants.CENTER);
        l.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        Dimension d = l.getPreferredSize();
        l.setPreferredSize(new Dimension(Math.max(100, d.width), Math.max(28, d.height)));
        return l;
    }


    public static JLabel caption(String text) {
        JLabel l = new JLabel(text.toUpperCase());
        l.setFont(FONT_SMALL);
        l.setForeground(MUTED);
        return l;
    }

    public static JLabel status() {
        JLabel l = new JLabel(" ");
        l.setFont(FONT_BOLD);
        l.setForeground(PRIMARY);
        return l;
    }

    public static JPanel card(LayoutManager layout) {
        JPanel p = new JPanel(layout) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                smooth(g2);
                g2.setColor(CARD);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.setColor(BORDER);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.dispose();
            }
        };
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(12, 16, 12, 16));
        return p;
    }

    public static JPanel formCard() {
        return card(new FlowLayout(FlowLayout.LEFT, 10, 6));
    }

    public static JPanel group(String caption, JButton... buttons) {
        JPanel g = card(new BorderLayout(0, 8));
        g.add(caption(caption), BorderLayout.NORTH);
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        row.setOpaque(false);
        for (JButton b : buttons) row.add(b);
        g.add(row, BorderLayout.CENTER);
        return g;
    }

    public static JPanel page(String title, String subtitle) {
        JPanel page = new JPanel(new BorderLayout(0, 16));
        page.setBackground(BG);
        page.setBorder(new EmptyBorder(24, 4, 8, 4));

        JLabel t = new JLabel(title);
        t.setFont(FONT_TITLE.deriveFont(18f));
        t.setForeground(TEXT);
        JLabel s = new JLabel(subtitle);
        s.setFont(FONT.deriveFont(13f));
        s.setForeground(MUTED);

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);
        t.setAlignmentX(Component.LEFT_ALIGNMENT);
        s.setAlignmentX(Component.LEFT_ALIGNMENT);
        header.add(t);
        header.add(Box.createVerticalStrut(2));
        header.add(s);
        page.add(header, BorderLayout.NORTH);
        return page;
    }

    public static JPanel top(JComponent c) {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        p.add(c, BorderLayout.NORTH);
        return p;
    }

    public static JTabbedPane tabs() {
        JTabbedPane t = new JTabbedPane();
        t.setUI(new ModernTabsUI());
        t.setFont(FONT_BOLD);
        t.setOpaque(false);
        t.setBackground(BG);
        return t;
    }

    public static JComponent tabHeader(JTabbedPane tabs, String title) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        p.setOpaque(false);

        JLabel l = new JLabel(title);
        l.setFont(FONT_BOLD);
        l.setForeground(TEXT);

        JButton x = new JButton("\u00D7") {
            @Override public void updateUI() { setUI(new BasicButtonUI()); }
        };
        x.setFont(FONT.deriveFont(Font.BOLD, 16f));
        x.setForeground(MUTED);
        x.setBorder(new EmptyBorder(0, 4, 0, 4));
        x.setContentAreaFilled(false);
        x.setFocusPainted(false);
        x.setOpaque(false);
        x.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        x.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { x.setForeground(DANGER_TEXT); }
            @Override public void mouseExited(MouseEvent e) { x.setForeground(MUTED); }
        });
        x.addActionListener(e -> {
            int i = tabs.indexOfTabComponent(p);
            if (i >= 0) tabs.removeTabAt(i);
        });

        p.add(l);
        p.add(x);
        return p;
    }

    private static final class ModernTabsUI extends BasicTabbedPaneUI {
        @Override protected void installDefaults() {
            super.installDefaults();
            tabInsets = new Insets(10, 10, 10, 10);
            selectedTabPadInsets = new Insets(0, 0, 0, 0);
            tabAreaInsets = new Insets(0, 0, 0, 0);
            contentBorderInsets = new Insets(0, 0, 0, 0);
        }

        @Override protected void paintTabBackground(Graphics g, int tabPlacement, int tabIndex,
                                                    int x, int y, int w, int h, boolean isSelected) {
        }

        @Override protected void paintTabBorder(Graphics g, int tabPlacement, int tabIndex,
                                                int x, int y, int w, int h, boolean isSelected) {
            if (isSelected) {
                g.setColor(PRIMARY);
                g.fillRect(x, y + h - 3, w, 3);
            }
        }

        @Override protected void paintContentBorder(Graphics g, int tabPlacement, int selectedIndex) {
            if (selectedIndex < 0 || selectedIndex >= tabPane.getTabCount()) return;
            Rectangle r = getTabBounds(tabPane, selectedIndex);
            int ly = r.y + r.height - 1;
            g.setColor(BORDER);
            g.drawLine(0, ly, r.x - 1, ly);
            g.drawLine(r.x + r.width, ly, tabPane.getWidth(), ly);
        }

        @Override protected void paintFocusIndicator(Graphics g, int tabPlacement, Rectangle[] rects,
                                                     int tabIndex, Rectangle iconRect,
                                                     Rectangle textRect, boolean isSelected) {
        }
    }
}