package com.autodrive.views;

import javax.swing.*;

/**
 * للمعاينة بس: بيفتح الشاشتين ببيانات تجريبية من غير داتابيز.
 * مش جزء من المشروع النهائي، ممكن تمسحه بعد التسليم.
 */
public class MasterDataPreview {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CustomersView customers = new CustomersView();
            customers.getTableModel().addRow(new Object[]{1, "29801011234567", "Ahmed Ali", "01012345678", "LIC-1001"});
            customers.getTableModel().addRow(new Object[]{2, "29905051234567", "Mona Hassan", "01198765432", "LIC-1002"});
            customers.getTableModel().addRow(new Object[]{3, "30001011234567", "Omar Khaled", "01234567890", "LIC-1003"});

            CarsView cars = new CarsView();
            cars.getTableModel().addRow(new Object[]{1, "ABC-1234", "Toyota Corolla", 800.00, 45200, "Available"});
            cars.getTableModel().addRow(new Object[]{2, "XYZ-5678", "Hyundai Elantra", 750.00, 61000, "Rented"});
            cars.getTableModel().addRow(new Object[]{3, "DEF-9012", "Kia Sportage", 1100.00, 30500, "Maintenance"});

            JTabbedPane tabs = new JTabbedPane();
            tabs.setFont(Theme.FONT_BOLD);
            tabs.addTab("Customers", customers);
            tabs.addTab("Cars", cars);

            JFrame f = new JFrame("AutoDrive - Master Data");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setContentPane(tabs);
            f.setSize(1000, 700);
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}
