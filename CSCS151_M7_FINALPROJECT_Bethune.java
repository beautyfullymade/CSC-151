// CSC151
// M7 Final Project - Tables & Chairs (Swing GUI Version)
// Toni Bethune
// Swing GUI program to calculate rental cost for tables and chairs
// Uses decision structures (switch) and a for loop

import javax.swing.*;
import java.awt.*;

public class CSCS151_M7_FINALPROJECT_Bethune extends JFrame {

    // Prices from SeatingInfo
    private static final double TABLE_PRICE = 20.0;
    private static final double CHAIR_PRICE = 10.0;

    // GUI components
    private JRadioButton rbTablesOnly;
    private JRadioButton rbChairsOnly;
    private JRadioButton rbBoth;
    private JTextField txtTables;
    private JTextField txtChairs;
    private JLabel lblSummary;
    private JLabel lblTotal;

    public static void main(String[] args) {
        // Start GUI on the Swing event thread
        SwingUtilities.invokeLater(() -> {
            CSCS151_M7_FINALPROJECT_Bethune app =
                    new CSCS151_M7_FINALPROJECT_Bethune();
            app.setVisible(true);
        });
    }

    // Constructor - build the GUI
    public CSCS151_M7_FINALPROJECT_Bethune() {
        setTitle("Wedding Tables & Chairs Rental - Bethune");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 350);
        setLocationRelativeTo(null); // center on screen

        // ===== Top title panel =====
        JLabel lblTitle = new JLabel("Wedding Tables & Chairs Rental Calculator", JLabel.CENTER);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 18));

        JLabel lblPrices = new JLabel("Tables: $20 each     |     Chairs: $10 each", JLabel.CENTER);

        JPanel topPanel = new JPanel(new GridLayout(2, 1));
        topPanel.add(lblTitle);
        topPanel.add(lblPrices);

        // ===== Radio buttons (decision structure choice) =====
        rbTablesOnly = new JRadioButton("Tables only");
        rbChairsOnly = new JRadioButton("Chairs only");
        rbBoth = new JRadioButton("Tables & Chairs", true); // default

        ButtonGroup group = new ButtonGroup();
        group.add(rbTablesOnly);
        group.add(rbChairsOnly);
        group.add(rbBoth);

        JPanel choicePanel = new JPanel();
        choicePanel.add(rbTablesOnly);
        choicePanel.add(rbChairsOnly);
        choicePanel.add(rbBoth);

        // ===== Input fields =====
        JLabel lblTables = new JLabel("Number of Tables:");
        txtTables = new JTextField(5);

        JLabel lblChairs = new JLabel("Number of Chairs:");
        txtChairs = new JTextField(5);

        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        inputPanel.add(lblTables);
        inputPanel.add(txtTables);
        inputPanel.add(lblChairs);
        inputPanel.add(txtChairs);

        // ===== Buttons =====
        JButton btnCalculate = new JButton("Calculate Total");
        JButton btnClear = new JButton("Clear");
        JButton btnExit = new JButton("Exit");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnCalculate);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnExit);

        // ===== Output labels =====
        lblSummary = new JLabel("Rental summary will appear here.", JLabel.CENTER);
        lblTotal = new JLabel("Total Cost: $0.00", JLabel.CENTER);

        JPanel outputPanel = new JPanel(new GridLayout(2, 1));
        outputPanel.add(lblSummary);
        outputPanel.add(lblTotal);

        // ===== Main layout =====
        setLayout(new BorderLayout(10, 10));
        add(topPanel, BorderLayout.NORTH);
        add(choicePanel, BorderLayout.CENTER);
        add(inputPanel, BorderLayout.WEST);
        add(buttonPanel, BorderLayout.SOUTH);
        add(outputPanel, BorderLayout.EAST);

        ((JComponent) getContentPane()).setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ===== Radio button behavior (enable/disable fields) =====
        rbTablesOnly.addActionListener(e -> {
            txtTables.setEnabled(true);
            txtChairs.setEnabled(false);
            txtChairs.setText("");
        });

        rbChairsOnly.addActionListener(e -> {
            txtTables.setEnabled(false);
            txtChairs.setEnabled(true);
            txtTables.setText("");
        });

        rbBoth.addActionListener(e -> {
            txtTables.setEnabled(true);
            txtChairs.setEnabled(true);
        });

        // Start with both enabled
        txtTables.setEnabled(true);
        txtChairs.setEnabled(true);

        // ===== Button actions =====
        btnCalculate.addActionListener(e -> calculateTotal());
        btnClear.addActionListener(e -> {
            txtTables.setText("");
            txtChairs.setText("");
            lblSummary.setText("Rental summary will appear here.");
            lblTotal.setText("Total Cost: $0.00");
        });
        btnExit.addActionListener(e -> System.exit(0));
    }

    // Method to calculate total cost (uses switch and a for loop)
    private void calculateTotal() {
        String choice;

        if (rbTablesOnly.isSelected()) {
            choice = "TABLES_ONLY";
        } else if (rbChairsOnly.isSelected()) {
            choice = "CHAIRS_ONLY";
        } else {
            choice = "BOTH";
        }

        int tables = 0;
        int chairs = 0;

        try {
            if (rbTablesOnly.isSelected() || rbBoth.isSelected()) {
                tables = parseNonNegativeInt(txtTables.getText(), "tables");
            }
            if (rbChairsOnly.isSelected() || rbBoth.isSelected()) {
                chairs = parseNonNegativeInt(txtChairs.getText(), "chairs");
            }
        } catch (NumberFormatException ex) {
            // Error already shown in parseNonNegativeInt
            return;
        }

        // Enforce the selected choice
        switch (choice) {
            case "TABLES_ONLY":
                chairs = 0;
                break;
            case "CHAIRS_ONLY":
                tables = 0;
                break;
            case "BOTH":
                // both as entered
                break;
            default:
                break;
        }

        // Use a for loop to calculate total
        int[] quantities = {tables, chairs};
        double[] prices = {TABLE_PRICE, CHAIR_PRICE};
        double totalCost = 0.0;

        for (int i = 0; i < quantities.length; i++) {
            totalCost += quantities[i] * prices[i];
        }

        double tableCost = tables * TABLE_PRICE;
        double chairCost = chairs * CHAIR_PRICE;

        StringBuilder summary = new StringBuilder("<html>Rental Summary:<br>");
        if (tables > 0) {
            summary.append("Tables: ")
                   .append(tables)
                   .append(" x $")
                   .append(String.format("%.2f", TABLE_PRICE))
                   .append(" = $")
                   .append(String.format("%.2f", tableCost))
                   .append("<br>");
        }
        if (chairs > 0) {
            summary.append("Chairs: ")
                   .append(chairs)
                   .append(" x $")
                   .append(String.format("%.2f", CHAIR_PRICE))
                   .append(" = $")
                   .append(String.format("%.2f", chairCost))
                   .append("<br>");
        }
        if (tables == 0 && chairs == 0) {
            summary.append("No items selected. Please enter quantities.");
        }
        summary.append("</html>");

        lblSummary.setText(summary.toString());
        lblTotal.setText("Total Cost: $" + String.format("%.2f", totalCost));
    }

    // Helper: parse non-negative integer, show error dialog if bad
    private int parseNonNegativeInt(String text, String fieldName)
            throws NumberFormatException {

        text = text.trim();
        if (text.isEmpty()) {
            text = "0"; // treat blank as zero
        }

        int value;
        try {
            value = Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a whole number (0 or greater) for " + fieldName + ".",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
            );
            throw new NumberFormatException();
        }

        if (value < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a number that is 0 or greater for " + fieldName + ".",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
            );
            throw new NumberFormatException();
        }

        return value;
    }
}