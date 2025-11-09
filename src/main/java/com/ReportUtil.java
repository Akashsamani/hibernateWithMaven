package com;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.HashMap;
import java.util.Map;

public class ReportUtil {
    public static void main(String[] args) {
        // Path to your compiled .jasper file
        String reportPath = "C:\\Users\\Akash\\JaspersoftWorkspace\\MyReports\\Invoice.jasper";

        // Database connection setup
        String url = "jdbc:mysql://localhost:3306/school_db"; // replace with your DB
        String user = "root"; // your DB username
        String password = "root"; // your DB password

        Connection connection = null;

        try {
            // Connect to database
            connection = DriverManager.getConnection(url, user, password);

            // Parameters map (if your report has any parameters)
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("StudentID", 12); // example parameter, change if needed

            // Fill report
            JasperPrint jasperPrint = JasperFillManager.fillReport(reportPath, parameters, connection);

            // View report
            JasperViewer.viewReport(jasperPrint, false);

            System.out.println("Report generated successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close connection
            if (connection != null) {
                try {
                    connection.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
