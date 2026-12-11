package com.autodrive.views;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * شاشة إدارة السيارات (Cars Management) - تصميم فقط.
 * الأعمدة مطابقة لجدول cars:
 * Car_ID, Plate_Number, Brand_Model, Daily_Rate, Current_Mileage, Status
 */
public class CarsView extends JPanel {

    public static final String[] COLUMNS =
            {"Car ID", "Plate Number", "Brand / Model", "Daily Rate", "Current Mileage", "Status"};

    /** عدّل القيم دي لو قيم Status في الداتابيز مختلفة. */
    public static final String[] STATUS_OPTIONS = {"Available", "Rented", "Maintenance"};

    private final JTextField txtId       = Theme.textField();
    private final JTextField txtPlate    = Theme.textField();
    private final JTextField txtBrand    = Theme.textField();
    private final JTextField txtRate     = Theme.textField();
    private final JTextField txtMileage  = Theme.textField();
    private final JComboBox<String> cmbStatus = Theme.comboBox(STATUS_OPTIONS);

    private final JComboBox<String> cmbFilter =
            Theme.comboBox(new String[]{"All", "Available", "Rented", "Maintenance"});
    private final JTextField txtSearch = Theme.textField();

    private final JButton btnAdd    = Theme.primaryButton("Add");
    private final JButton btnUpdate = Theme.primaryButton("Update");
    private final JButton btnDelete = Theme.dangerButton("Delete");
    private final JButton btnClear  = Theme.secondaryButton("Clear");

    private final DefaultTableModel tableModel = new DefaultTableModel(COLUMNS, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(tableModel);

    public CarsView() {
        setLayout(new BorderLayout(0, 16));
        setBackground(Theme.BACKGROUND);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        add(Theme.title("Cars Management"), BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(0, 16));
        center.setOpaque(false);
        center.add(buildForm(), BorderLayout.NORTH);
        center.add(buildTablePanel(), BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        txtId.setEditable(false);
        txtId.setBackground(Theme.BACKGROUND);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) fillFormFromSelection();
        });
        btnClear.addActionListener(e -> clearForm());
    }

    private JComponent buildForm() {
        JPanel card = Theme.card(new BorderLayout(0, 14));

        JPanel fields = new JPanel(new GridBagLayout());
        fields.setOpaque(false);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 8, 6, 8);
        g.fill = GridBagConstraints.HORIZONTAL;

        addField(fields, g, 0, 0, "Car ID", txtId);
        addField(fields, g, 1, 0, "Plate Number", txtPlate);
        addField(fields, g, 2, 0, "Brand / Model", txtBrand);
        addField(fields, g, 0, 1, "Daily Rate", txtRate);
        addField(fields, g, 1, 1, "Current Mileage", txtMileage);
        addField(fields, g, 2, 1, "Status", cmbStatus);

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

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        right.setOpaque(false);
        JLabel f = new JLabel("Status:");
        f.setFont(Theme.FONT_BASE);
        f.setForeground(Theme.TEXT_MUTED);
        txtSearch.setPreferredSize(new Dimension(220, 34));
        txtSearch.setToolTipText("Search by plate or brand/model");
        cmbFilter.setPreferredSize(new Dimension(130, 34));
        right.add(f);
        right.add(cmbFilter);
        right.add(txtSearch);

        top.add(Theme.label("Fleet"), BorderLayout.WEST);
        top.add(right, BorderLayout.EAST);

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
        txtPlate.setText(String.valueOf(tableModel.getValueAt(r, 1)));
        txtBrand.setText(String.valueOf(tableModel.getValueAt(r, 2)));
        txtRate.setText(String.valueOf(tableModel.getValueAt(r, 3)));
        txtMileage.setText(String.valueOf(tableModel.getValueAt(r, 4)));
        cmbStatus.setSelectedItem(String.valueOf(tableModel.getValueAt(r, 5)));
    }

    public void clearForm() {
        table.clearSelection();
        txtId.setText("");
        txtPlate.setText("");
        txtBrand.setText("");
        txtRate.setText("");
        txtMileage.setText("");
        cmbStatus.setSelectedIndex(0);
        txtPlate.requestFocusInWindow();
    }

    // ===== للربط مع الـ Controller / DAO =====
    public JTextField getTxtId()        { return txtId; }
    public JTextField getTxtPlate()     { return txtPlate; }
    public JTextField getTxtBrand()     { return txtBrand; }
    public JTextField getTxtRate()      { return txtRate; }
    public JTextField getTxtMileage()   { return txtMileage; }
    public JComboBox<String> getCmbStatus() { return cmbStatus; }
    public JComboBox<String> getCmbFilter() { return cmbFilter; }
    public JTextField getTxtSearch()    { return txtSearch; }
    public JButton getBtnAdd()          { return btnAdd; }
    public JButton getBtnUpdate()       { return btnUpdate; }
    public JButton getBtnDelete()       { return btnDelete; }
    public JButton getBtnClear()        { return btnClear; }
    public JTable getTable()            { return table; }
    public DefaultTableModel getTableModel() { return tableModel; }
}
