/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author HMB-8
 */
public class DBUtil {
    public static Connection conn;
    public static void openConnection(String dbUrl,String username,String password) {
        if(conn == null){
                           

            try {
                 Class.forName("oracle.jdbc.driver.OracleDriver");
                conn= DriverManager.getConnection(dbUrl,username,password);
                System.out.println("Connection Opened !");
            }
            catch (SQLException ex) {
                System.out.println("Error in opening Connection");
                ex.printStackTrace();
            }
            catch(ClassNotFoundException ex){
                ex.printStackTrace();
            }
        }
    }
    public static void closeConnection(){
        if(conn !=null){
        try {
            conn.close();
            System.err.println("Connection Closed !");
        } catch (Exception ex) {
            System.out.println("Error in c;osing connection !");
            ex.printStackTrace();
        }
    }
    }
    public static Connection provideConnection(){
        return conn;
    }
    public static void closeResultSet(ResultSet rs){
        if(rs!=null){
            try {
                rs.close();
            } catch (SQLException ex) {
                System.out.println("error in closing ResultSet !");
                ex.printStackTrace();
            }
        }
    }
       public static void closeStatement(Statement st){
        if(st!=null){
            try {
                st.close();
            } catch (SQLException ex) {
                System.out.println("error in closing Statement !");
                ex.printStackTrace();
            }
        }
    }

    public static void closeConnection(PreparedStatement ps) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
}

