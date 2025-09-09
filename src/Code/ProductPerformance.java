/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Code;

/**
 *
 * @author afker
 */
import DBA.Database;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.sql.*;
import org.jfree.chart.plot.PlotOrientation;

public class ProductPerformance {

    public JPanel createClusteredChartPanel() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        try {
            Connection con = Database.getConnection();
            String query = "SELECT product_name, SUM(quantity) AS total_quantity, SUM(total_price) AS total_sales FROM Sales GROUP BY product_name ORDER BY product_name";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String productName = rs.getString("product_name");
                int quantity = rs.getInt("total_quantity");
                double sales = rs.getDouble("total_sales");

                dataset.addValue(quantity, "Quantity Sold", productName);
                dataset.addValue(sales, "Total Sales", productName);
            }

            rs.close();
            pst.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        JFreeChart chart = ChartFactory.createBarChart(
                "Product Performance",
                "Product",
                "Value",
                dataset,
                PlotOrientation.VERTICAL,
                true, // include legend
                true, // enable tooltips ✅
                false // no URLs
        );

        return new ChartPanel(chart);
    }
}
