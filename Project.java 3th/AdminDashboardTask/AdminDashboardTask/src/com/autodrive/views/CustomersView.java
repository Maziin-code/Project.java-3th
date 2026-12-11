package com.autodrive.views;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * شاشة إدارة العملاء (Customers Management) - تصميم فقط.
 * الأعمدة مطابقة لجدول customers:
 * Customer_ID, National_ID, Full_Name, Phone_Number, License_Number
 *
 * الشخص المسؤول عن الربط يقدر يستخدم getters/الأزرار/الـ tableModel
 * ويربطهم بالـ DAO.
 */
public class CustomersView extends JPanel {

    public static final String[] COLUMNS =
            {"Customer ID", "National ID", "Full Name", "Phone Number", "License Number"};

    private final JTextField txtId        = Theme.textField();
    private final JTextField txtNationalId = Theme.textField();
    private final JTextField txtFullName  = Theme.textField();
    private final JTextField txtPhone     = Theme.textField();
    private final JTextField txtLicense   = Theme.textField();
    private final JTextField txtSearch    = Theme.textField();

    private final JButton btnAdd    = Theme.primaryButton("Add");
    private final JButton btnUpdate = Theme.primaryButton("Update");
    private final JButton btnDelete = Theme.dangerButton("Delete");
    private final JButton btnClear  = Theme.secondaryButton("Clear");

    private final DefaultTableModel tableModel = new DefaultTableModel(COLUMNS, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(tableModel);

    public CustomersView() {
        setLayout(new BorderLayout(0, 16));
        setBackground(Theme.BACKGROUND);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        add(buildHeader(), BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(0, 16));
        center.setOpaque(false);
        center.add(buildForm(), BorderLayout.NORTH);
        center.add(buildTablePanel(), BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        // Customer ID بيتولد تلقائياً من الداتابيز
        txtId.setEditable(false);
        txtId.setBackground(Theme.BACKGROUND);

        // لما المستخدم يختار صف، البيانات تظهر في الفورم
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) fillFormFromSelection();
        });
        btnClear.addActionListener(e -> clearForm());
    }

    private JComponent buildHeader() {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        p.add(Theme.title("Customers Management"), BorderLayout.WEST);
        return p;
    }

    private JComponent buildForm() {
        JPanel card = Theme.card(new BorderLayout(0, 14));

        JPanel fields = new JPanel(new GridBagLayout());
        fields.setOpaque(false);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 8, 6, 8);
        g.fill = GridBagConstraints.HORIZONTAL;

        addField(fields, g, 0, 0, "Customer ID", txtId);
        addField(fields, g, 1, 0, "National ID", txtNationalId);
        addField(fields, g, 0, 1, "Full Name", txtFullName);
        addField(fields, g, 1, 1, "Phone Number", txtPhone);
        addField(fields, g, 0, 2, "License Number", txtLicense);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttons.setOpaque(false);
        buttons.add(btnClear);
        buttons.add(btnDelete);
        buttons.add(btnUpdate);
        buttons.add(btnAdd);

        card.add(fields, BorderLayout.CENTER);
        card.add(buttons, BorderLayout.SOUTH);
        return card;
    }

    private void addField(JPanel p, GridBagConstraints g, int col, int row, String label, JComponent input) {
        JPanel box = new JPanel(new BorderLayout(0, 4));
        box.setOpaque(false);
        box.add(Theme.label(label), BorderLayout.NORTH);
        box.add(input, BorderLayout.CENTER);
        g.gridx = col;
        g.gridy = row;
        g.weightx = 1;
        p.add(box, g);
    }

    private JComponent buildTablePanel() {
        JPanel card = Theme.card(new BorderLayout(0, 12));

        JPanel top = new JPanel(new BorderLayout(10, 0));
        top.setOpaque(false);
        JLabel lbl = Theme.label("Customers List");
        txtSearch.setPreferredSize(new Dimension(260, 34));
        txtSearch.setToolTipText("Search by name, national ID, phone or license");
        JPanel searchBox = new JPanel(new BorderLayout(8, 0));
        searchBox.setOpaque(false);
        JLabel s = new JLabel("Search:");
        s.setFont(Theme.FONT_BASE);
        s.setForeground(Theme.TEXT_MUTED);
        searchBox.add(s, BorderLayout.WEST);
        searchBox.add(txtSearch, BorderLayout.CENTER);
        top.add(lbl, BorderLayout.WEST);
        top.add(searchBox, BorderLayout.EAST);

        Theme.styleTable(table);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        sp.getViewport().setBackground(Theme.CARD);

        card.add(top, BorderLayout.NORTH);
        card.add(sp, BorderLayout.CENTER);
        return card;
    }

    private void fillFormFromSelection() {
        int viewRow = table.getSelectedRow();
        if (viewRow < 0) return;
        int r = table.convertRowIndexToModel(viewRow);
        txtId.setText(String.valueOf(tableModel.getValueAt(r, 0)));
        txtNationalId.setText(String.valueOf(tableModel.getValueAt(r, 1)));
        txtFullName.setText(String.valueOf(tableModel.getValueAt(r, 2)));
        txtPhone.setText(String.valueOf(tableModel.getValueAt(r, 3)));
        txtLicense.setText(String.valueOf(tableModel.getValueAt(r, 4)));
    }

    public void clearForm() {
        table.clearSelection();
        txtId.setText("");
        txtNationalId.setText("");
        txtFullName.setText("");
        txtPhone.setText("");
        txtLicense.setText("");
        txtNationalId.requestFocusInWindow();
    }

    // ===== للربط مع الـ Controller / DAO =====
    public JTextField getTxtId()         { return txtId; }
    public JTextField getTxtNationalId() { return txtNationalId; }
    public JTextField getTxtFullName()   { return txtFullName; }
    public JTextField getTxtPhone()      { return txtPhone; }
    public JTextField getTxtLicense()    { return txtLicense; }
    public JTextField getTxtSearch()     { return txtSearch; }
    public JButton getBtnAdd()           { return btnAdd; }
    public JButton getBtnUpdate()        { return btnUpdate; }
    public JButton getBtnDelete()        { return btnDelete; }
    public JButton getBtnClear()         { return btnClear; }
    public JTable getTable()             { return table; }
    public DefaultTableModel getTableModel() { return tableModel; }
}
