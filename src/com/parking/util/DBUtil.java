package com.parking.util;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
public static Connection getDBConnection() throws SQLException{
	   String url = "jdbc:mysql://localhost:3306/parkinglotmanagementsystem";
       String username = "parkinguser";
       String password = "parking";

       return DriverManager.getConnection(url, username, password);
} 


} 
 