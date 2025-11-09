package com.JDBCDemo;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertDemo {
    public static void main(String[] args) throws Exception {


        String course = "ps";
        String duration = "3 month";
        String city = "Karachi";
        String name = "ABC";

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection
                ("jdbc:mysql://localhost:3306/school_db", "root", "root");


//        // Use Statement instead of PreparedStatement
//        Statement stmt = con.createStatement();
//
//        // Build SQL query by concatenating values
//        String query = "INSERT INTO student(course, duration, city, name) " +
//                "VALUES ('" + course + "', '" + duration + "', '" + city + "', '" + name + "')";
//
//        int i = stmt.executeUpdate(query);

        PreparedStatement ps = con.prepareStatement
                ( "INSERT INTO student(course, duration, city, name) VALUES (?, ?, ?, ?)");
//        ps.setInt(1, id);
        ps.setString(1, course);
        ps.setString(2, duration);
        ps.setString(3,city);
        ps.setString(4, name);

        int i = ps.executeUpdate();
        if (i > 0) {
            System.out.println("Success");
        } else {
            System.out.println("fail");
        }

    }
}
