package Code;

import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.FileOutputStream;

public class CustomerAnalysis {

    private int totalCustomers;
    private double totalRevenue;

    public JPanel createCustomerTablePanel() {
        // Outer container panel
        JPanel panel = new JPanel(new BorderLayout());

        String[] columnNames = {"Customer ID", "Products Bought", "Total Spent", "Branches Used"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        totalCustomers = 0;
        totalRevenue = 0;

        try {
            Connection con = DBA.Database.getConnection();
            String query = "SELECT customer_id, "
                    + "GROUP_CONCAT(DISTINCT product_name SEPARATOR ', ') AS products_bought, "
                    + "SUM(total_price) AS total_spent, "
                    + "GROUP_CONCAT(DISTINCT region SEPARATOR ', ') AS branches_used "
                    + "FROM Sales GROUP BY customer_id";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String customerId = rs.getString("customer_id");
                String products = rs.getString("products_bought");
                double totalSpent = rs.getDouble("total_spent");
                String branches = rs.getString("branches_used");

                Object[] rowData = {customerId, products, totalSpent, branches};
                model.addRow(rowData);

                totalCustomers++;
                totalRevenue += totalSpent;
            }

            rs.close();
            pst.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        JTable table = new JTable(model);

        // Summary label
        String formattedRevenue = String.format("Rs. %.2f", totalRevenue);
        JLabel summaryLabel = new JLabel("Total Customers: " + totalCustomers + " | Total Revenue: " + formattedRevenue);

        // PDF export button
        JButton btnDownloadPDF = new JButton("Download PDF");
        btnDownloadPDF.addActionListener(e -> generatePDF(model));

        // Footer panel
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        footerPanel.add(summaryLabel);
        footerPanel.add(btnDownloadPDF);

        // Inner container with table + footer
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.add(new JScrollPane(table));   // scrolls the table if needed
        contentPanel.add(footerPanel);              // footer sticks below the table

        // Wrap everything inside a scroll pane
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    // PDF Report
    private void generatePDF(DefaultTableModel model) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Customer Analysis PDF");

        // Set default file name
        fileChooser.setSelectedFile(new java.io.File("CustomerAnalysis.pdf"));

        int userSelection = fileChooser.showSaveDialog(null);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            java.io.File fileToSave = fileChooser.getSelectedFile();

            // Ensure .pdf extension
            String filePath = fileToSave.getAbsolutePath();
            if (!filePath.toLowerCase().endsWith(".pdf")) {
                filePath += ".pdf";
            }

            try {
                Document document = new Document();
                PdfWriter.getInstance(document, new FileOutputStream(filePath));
                document.open();

                document.add(new Paragraph("Customer Analysis Report"));
                document.add(new Paragraph("Total Customers: " + totalCustomers));
                document.add(new Paragraph("Total Revenue: Rs. " + String.format("%.2f", totalRevenue)));
                document.add(new Paragraph(" ")); // spacing

                PdfPTable pdfTable = new PdfPTable(model.getColumnCount());
                pdfTable.setWidthPercentage(100);

                // Headers
                for (int i = 0; i < model.getColumnCount(); i++) {
                    pdfTable.addCell(new PdfPCell(new Phrase(model.getColumnName(i))));
                }

                // Rows
                for (int row = 0; row < model.getRowCount(); row++) {
                    for (int col = 0; col < model.getColumnCount(); col++) {
                        Object value = model.getValueAt(row, col);
                        pdfTable.addCell(value != null ? value.toString() : "");
                    }
                }

                document.add(pdfTable);
                document.close();

                JOptionPane.showMessageDialog(null, "PDF saved at:\n" + filePath);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Failed to generate PDF.");
            }
        }
    }
}
