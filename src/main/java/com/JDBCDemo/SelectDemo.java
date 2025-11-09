package com.JDBCDemo;

import com.mysql.cj.jdbc.Driver;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SelectDemo {
    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection
                ("jdbc:mysql://localhost:3306/school_db", "root", "root");
        PreparedStatement ps = con.prepareStatement("select * from student");
        ResultSet rs = ps.executeQuery();

        while (rs.next())
        {
            String course = rs.getString("course");
            System.out.println("Course :"+ course);
            System.out.println("-----------");

            String duration = rs.getString("duration");
            System.out.println("Duration :"+ duration);
            System.out.println("-----------");

            String city = rs.getString("city");
            System.out.println("City :"+ city);
            System.out.println("-----------");

            String name = rs.getString("name");
            System.out.println("Name :"+name);
            System.out.println("-----------");

        }

    }

}