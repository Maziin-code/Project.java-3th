package com.autodrive.views;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;

/**
 * مكان واحد لكل الألوان والخطوط.
 * عدّل القيم هنا بس عشان تطابق ألوان الجروب، وكل الشاشات هتتغير لوحدها.
 */
public final class Theme {
    private Theme() {}

    // ===== الألوان (غيّرها حسب الجروب) =====
    public static final Color PRIMARY       = new Color(0x1F, 0x3A, 0x5F);
    public static final Color PRIMARY_HOVER = new Color(0x2B, 0x50, 0x82);
    public static final Color ACCENT        = new Color(0x2E, 0x86, 0xDE);
    public static final Color DANGER        = new Color(0xC0, 0x39, 0x2B);
    public static final Color BACKGROUND    = new Color(0xF4, 0xF6, 0xF9);
    public static final Color CARD          = Color.WHITE;
    public static final Color BORDER        = new Color(0xD5, 0xDB, 0xE3);
    public static final Color TEXT          = new Color(0x22, 0x2B, 0x38);
    public static final Color TEXT_MUTED    = new Color(0x6B, 0x77, 0x88);
    public static final Color TABLE_ALT_ROW = new Color(0xF0, 0xF4, 0xFA);
    public static final Color TABLE_SELECT  = new Color(0xCF, 0xE3, 0xFA);

    // ===== الخطوط =====
    public static final Font FONT_BASE  = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_BOLD  = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);

    // ===== مكونات جاهزة =====
    public static JLabel title(String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_TITLE);
        l.setForeground(PRIMARY);
        return l;
    }

    public static JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_BOLD);
        l.setForeground(TEXT);
        return l;
    }

    public static JTextField textField() {
        JTextField f = new JTextField();
        f.setFont(FONT_BASE);
        f.setForeground(TEXT);
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER), new EmptyBorder(6, 8, 6, 8)));
        return f;
    }

    public static <T> JComboBox<T> comboBox(T[] items) {
        JComboBox<T> c = new JComboBox<>(items);
        c.setFont(FONT_BASE);
        c.setBackground(Color.WHITE);
        return c;
    }

    /** زر رئيسي (ملوّن) أو ثانوي (أبيض بإطار) أو خطر (أحمر). */
    public static JButton button(String text, Color bg, Color fg) {
        JButton b = new JButton(text);
        b.setFont(FONT_BOLD);
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(bg.equals(Color.WHITE) ? BORDER : bg),
                new EmptyBorder(8, 18, 8, 18)));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static JButton primaryButton(String text)   { return button(text, PRIMARY, Color.WHITE); }
    public static JButton secondaryButton(String text) { return button(text, Color.WHITE, TEXT); }
    public static JButton dangerButton(String text)    { return button(text, DANGER, Color.WHITE); }

    /** يعمل ستايل موحّد لأي JTable. */
    public static void styleTable(JTable t) {
        t.setFont(FONT_BASE);
        t.setForeground(TEXT);
        t.setRowHeight(30);
        t.setGridColor(BORDER);
        t.setShowVerticalLines(false);
        t.setSelectionBackground(TABLE_SELECT);
        t.setSelectionForeground(TEXT);
        t.setFillsViewportHeight(true);
        t.setAutoCreateRowSorter(true);

        JTableHeader h = t.getTableHeader();
        h.setFont(FONT_BOLD);
        h.setBackground(PRIMARY);
        h.setForeground(Color.WHITE);
        h.setPreferredSize(new Dimension(0, 34));
        h.setReorderingAllowed(false);

        t.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean selected, boolean focus, int row, int col) {
                Component c = super.getTableCellRendererComponent(table, value, selected, focus, row, col);
                if (!selected) c.setBackground(row % 2 == 0 ? CARD : TABLE_ALT_ROW);
                setBorder(new EmptyBorder(0, 8, 0, 8));
                return c;
            }
        });
    }

    /** بطاقة بيضاء بإطار خفيف. */
    public static JPanel card(LayoutManager layout) {
        JPanel p = new JPanel(layout);
        p.setBackground(CARD);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER), new EmptyBorder(16, 16, 16, 16)));
        return p;
    }
}
