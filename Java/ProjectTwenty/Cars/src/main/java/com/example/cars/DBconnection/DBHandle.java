package com.example.cars.DBconnection;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBHandle {
    //Connection con = DriverManager.getConnection("url");
    //void load(InputStream inStream)
    //String getProperty(String key)


    public Connection getDbConnection() {
        try {
            Class.forName("org.sqlite.JDBC");
        }
        catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        Properties props = new Properties();
        try(InputStream in = Files.newInputStream(Paths.get("src/main/resources/database.properties"))) {
            props.load(in);
            String url = props.getProperty("url");
            dbConnection = DriverManager.getConnection(url);
            System.out.println("!!!!");
        }
        catch (IOException | SQLException E){
            E.printStackTrace();

        }
        return dbConnection;
    }
    public Connection dbConnection;

}
