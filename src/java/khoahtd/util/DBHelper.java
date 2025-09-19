/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package khoahtd.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Dang Khoa
 */
public class DBHelper {
    public static Connection makeConnection() 
        throws ClassNotFoundException, SQLException {
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        String url = "jdbc:sqlserver:"
                + "//localhost:1433"
                + ";databaseName=PRJSE1824";
        Connection con = DriverManager.getConnection(url, "sa", "12345");
        return con;
    }
}
