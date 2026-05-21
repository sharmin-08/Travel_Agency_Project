package bd.edu.seu.finalproject.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionSingleTone {

    private static final String DB_HOST = "localhost";
    private static final String DB_PORT = "3306";
    private static final String DB_USER = "root";
    private static final String DB_NAME = "travel";
    private static final String DB_PASSWORD = "thv@30@8";
    private static final String DB_URL = "jdbc:mysql://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME;

    private static Connection connection;
    private static ConnectionSingleTone instance = new ConnectionSingleTone();

    private  ConnectionSingleTone() {
        try{
            connection = DriverManager.getConnection(DB_URL,DB_USER,DB_PASSWORD);
        } catch(SQLException ex)
        {
            IO.println("Faield to connect database");
            ex.printStackTrace();
        }
    }

    public static Connection getConnection() {
        return connection;
    }
}
