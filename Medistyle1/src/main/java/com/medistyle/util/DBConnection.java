package com.medistyle.util;

import java.sql.*;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try {
            System.out.println("STEP 1: Loading driver...");
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.println("STEP 2: Connecting to DB...");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/medistyle",
                "root",
                "root"   
            );

            System.out.println("STEP 3: Connection SUCCESS");

        } catch(Exception e) {
            System.out.println("❌ CONNECTION FAILED:");
            e.printStackTrace();
        }

        return con;
    }
}