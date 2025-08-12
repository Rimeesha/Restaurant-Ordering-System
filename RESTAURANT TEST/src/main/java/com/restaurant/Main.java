package com.restaurant;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame {
    private JTextField txtCustomerName, txtEmployeeName, txtItemName, txtPrice, txtQty;
    private JComboBox<String> cmbSize;
    private JTable table;
    private JLabel lblGrandTotal;
    private DefaultTableModel model;

    public Main() {
        setTitle("Restaurant Ordering System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 500);
        setLocationRelativeTo(null);

        // Top Panel - Customer & Employee Details
        JPanel panelTop = new JPanel(new GridLayout(3, 4, 10, 5));
        panelTop.setBorder(BorderFactory.createTitledBorder("Order Details"));

        panelTop.add(new JLabel("Customer Name:"));
        txtCustomerName = new JTextField();
        panelTop.add(txtCustomerName);

        panelTop.add(new JLabel("Employee Name:"));
        txtEmployeeName = new JTextField();
        panelTop.add(txtEmployeeName);

        panelTop.add(new JLabel("Item Name:"));
        txtItemName = new JTextField();
        panelTop.add(txtItemName);

        panelTop.add(new JLabel("Size:"));
        cmbSize = new JComboBox<>(new String[]{"None", "Small", "Medium", "Large"});
        panelTop.add(cmbSize);

        panelTop.add(new JLabel("Price (RM):"));
        txtPrice = new JTextField();
        panelTop.add(txtPrice);

        panelTop.add(new JLabel("Quantity:"));
        txtQty = new JTextField();
        panelTop.add(txtQty);

        add(panelTop, BorderLayout.NORTH);

        // Table
        String[] columns = {"Customer", "Employee", "Item", "Size", "Price", "Qty", "Total"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Bottom Panel
        JPanel panelBottom = new JPanel(new BorderLayout());

        JPanel panelButtons = new JPanel();
        JButton btnAdd = new JButton("Add Item");
        JButton btnRemove = new JButton("Remove Selected");
        JButton btnClear = new JButton("Clear Order");
        JButton btnExit = new JButton("Exit");

        panelButtons.add(btnAdd);
        panelButtons.add(btnRemove);
        panelButtons.add(btnClear);
        panelButtons.add(btnExit);

        panelBottom.add(panelButtons, BorderLayout.CENTER);

        lblGrandTotal = new JLabel("Grand Total: RM0.00", SwingConstants.RIGHT);
        lblGrandTotal.setFont(new Font("Arial", Font.BOLD, 16));
        panelBottom.add(lblGrandTotal, BorderLayout.SOUTH);

        add(panelBottom, BorderLayout.SOUTH);

        // Button Actions
        btnAdd.addActionListener(e -> {
            try {
                String customer = txtCustomerName.getText();
                String employee = txtEmployeeName.getText();
                String item = txtItemName.getText();
                String size = (String) cmbSize.getSelectedItem();
                double price = Double.parseDouble(txtPrice.getText());
                int qty = Integer.parseInt(txtQty.getText());
                double total = price * qty;

                model.addRow(new Object[]{customer, employee, item, size, price, qty, total});
                updateGrandTotal();
                clearItemFields();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid details!");
            }
        });

        btnRemove.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                model.removeRow(row);
                updateGrandTotal();
            } else {
                JOptionPane.showMessageDialog(this, "Select a row to remove.");
            }
        });

        btnClear.addActionListener(e -> {
            model.setRowCount(0);
            updateGrandTotal();
        });

        btnExit.addActionListener(e -> System.exit(0));

        // Auto price update based on size
        cmbSize.addActionListener(e -> updatePriceBasedOnSelection());

        // Auto price update based on item name when typing
        txtItemName.addActionListener(e -> updatePriceBasedOnSelection());
    }

    private void updatePriceBasedOnSelection() {
        String size = (String) cmbSize.getSelectedItem();
        String item = txtItemName.getText().trim().toLowerCase();

        if (!size.equals("None")) {
            // Price by size
            switch (size) {
                case "Small": txtPrice.setText("5.00"); break;
                case "Medium": txtPrice.setText("8.00"); break;
                case "Large": txtPrice.setText("12.00"); break;
            }
        } else {
            // Price by item name
            if (item.equals("pasta")) txtPrice.setText("10.00");
            else if (item.equals("burger")) txtPrice.setText("7.00");
            else if (item.equals("pizza")) txtPrice.setText("15.00");
            else if (item.equals("salad")) txtPrice.setText("6.00");
            else txtPrice.setText(""); // Unknown item
        }
    }

    private void updateGrandTotal() {
        double sum = 0;
        for (int i = 0; i < model.getRowCount(); i++) {
            sum += (double) model.getValueAt(i, 6);
        }
        lblGrandTotal.setText(String.format("Grand Total: RM%.2f", sum));
    }

    private void clearItemFields() {
        txtItemName.setText("");
        txtPrice.setText("");
        txtQty.setText("");
        cmbSize.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
