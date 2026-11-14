/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javacalamusteste;

/**
 *
 * @author Otto
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SelectApp {
   static Connection connect() {
       // SQLite connection string
       //String url = "jdbc:sqlite:/Calamus/JavaCalamus2006/JavaCalamusTeste/bd/calamus.s3db";  //"jdbc:sqlite:bd/calamus.s3db";
       String url = "jdbc:sqlite:./bd/calamus.s3db";  //"jdbc:sqlite:bd/calamus.s3db";
       
       Connection conn = null;
       try {
           conn = DriverManager.getConnection(url);
       } catch (SQLException e) {
           System.out.println(e.getMessage());
       }   
       return conn;
   }    
}
