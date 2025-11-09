package com.start;

import java.sql.Connection;
import java.sql.DriverManager;

public class CP {
        static Connection con;
    public static Connection createC(){
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");

                Connection con = DriverManager.getConnection
                        ("jdbc:mysql://localhost:3306/school_db", "root", "root");

            }catch (Exception e){
                e.printStackTrace();
            }
            return con;
    }
}
