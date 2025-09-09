package Code;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author afker
 */
import DBA.Database;
import java.sql.*;
import javax.swing.JPanel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

public class BestSellingProducts {

    public JPanel createChartPanel() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        // DB connection
        try {
            Connection con = Database.getConnection();
            String query = "SELECT product_name, SUM(quantity) AS total_quantity FROM Sales GROUP BY product_name ORDER BY total_quantity DESC";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String productName = rs.getString("product_name");
                int totalQuantity = rs.getInt("total_quantity");
                dataset.addValue(totalQuantity, "Quantity Sold", productName);
            }

            rs.close();
            pst.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Create the chart
        JFreeChart barChart = ChartFactory.createBarChart(
                "Best Selling Products",
                "Product",
                "Quantity Sold",
                dataset,
                PlotOrientation.VERTICAL,
                true, // include legend
                true, // enable tooltips ✅
                false
        );

        return new ChartPanel(barChart);
    }
}
