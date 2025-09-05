package com.example.jdbc;

import java.sql.*;
import java.util.*;
import java.io.*;

public class DB {
    private static Properties props = new Properties();
    static {
        try {
            InputStream in = DB.class.getClassLoader().getResourceAsStream("db.properties");
            props.load(in);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public static Connection get() {
        try {
            return DriverManager.getConnection(props.getProperty("url"), props.getProperty("user"), props.getProperty("password"));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}