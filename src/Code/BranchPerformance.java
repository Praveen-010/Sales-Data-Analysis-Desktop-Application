/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Code;

import DBA.Database;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
import javax.swing.*;
import java.sql.*;

public class BranchPerformance {

    public JPanel createChartPanel() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        try {
            Connection con = Database.getConnection();
            String query = "SELECT region, SUM(total_price) AS total_sales " +
                           "FROM Sales GROUP BY region ORDER BY total_sales DESC";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String region = rs.getString("region");
                double totalSales = rs.getDouble("total_sales");
                dataset.addValue(totalSales, "Total Sales", region);
            }

            rs.close();
            pst.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        JFreeChart chart = ChartFactory.createBarChart(
                "Branch Performance",
                "Branch (Region)",
                "Total Sales (Rs.)",
                dataset
        );

        return new ChartPanel(chart);
    }
}
