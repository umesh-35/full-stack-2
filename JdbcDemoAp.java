package com.klef.jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;

public class JdbcDemoAp {

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/fullstack?useSSL=false&serverTimezone=UTC";
            String user = "jdbcuser";
            String pass = "Dondapati@1";

            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("Connected successfully");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
