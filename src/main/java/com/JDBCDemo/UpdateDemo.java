package com.JDBCDemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateDemo {
    public static void main(String[] args) throws Exception
    {
        String city= "Islamkot";
        String name= "Wajjad";

    Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con= DriverManager.getConnection
                ("jdbc:mysql://localhost:3306/school_db","root","root");
        PreparedStatement ps= con.prepareStatement
                ("update student set city=? where name=?");
        ps.setString(1, city);
        ps.setString(2, name);

        int count= ps.executeUpdate();

        if (count>0){
            System.out.println("updated successfully");
        }
        else {
            System.out.println("update fail");
        }
        con.close();
    }
}
