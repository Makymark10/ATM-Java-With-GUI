/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atm;
import java.util.logging.*;
import java.util.*;
import java.sql.*;
import java.time.LocalDateTime;  
import java.time.format.DateTimeFormatter; 
/**
 *
 * @author Acer
 */
public class historyTran {
    tempStoreData id = new tempStoreData();
    String[] hisOfTransac = new String[2]; 
    public void getTransaction() {
        id.retrieveUserInfo();
        String URL = "jdbc:mysql://localhost:3306/atm";
        String User = "root";
        String userPassDB = "admin123";
        
        Properties dbInfo = new Properties();
        dbInfo.put("user", User);
        dbInfo.put("password", userPassDB);
        try(Connection conn = DriverManager.getConnection(URL, User, userPassDB); //opt0
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery("SELECT * FROM transactionhistory WHERE idmoneyBalance =" + id.USPFMLM[0])){
            Class.forName("com.mysql.cj.jdbc.Driver");
                
            while(rs.next()) {
               String date = rs.getString("Date");
               String time = rs.getString("Time");
               String type = rs.getString("Type");
               String value = rs.getString("Value");
               
               String[] userTransac = {date, time, type, value};
               //DefaultTableModel userTransac = (DefaultTableModel).jTable.getModel();
            }
        } 
        //this will print if the connection has been fial to connect or there is something wrong in the database
        catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(connnectDBs.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void setDate() {
        LocalDateTime myDateObj = LocalDateTime.now();  
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("E/MMM/dd/yyyy");  

        String formattedDate = myDateObj.format(myFormatObj);

        hisOfTransac[0] = formattedDate; 
    }
    
    public void setTime() {
        LocalDateTime myDateObj = LocalDateTime.now();  
        DateTimeFormatter military = DateTimeFormatter.ofPattern("hh:mm a");  

        String formattedDate = myDateObj.format(military);

        hisOfTransac[1] = formattedDate; 
    }
    
    
    public void storeRecentTrans(String type, String value) {
        passAuthenticate AU = new passAuthenticate();
        PreparedStatement pst;
        String URL = "jdbc:mysql://localhost:3306/atm";
        String User = "root";
        String userPassDB = "admin123";
        
        Properties dbInfo = new Properties();
        dbInfo.put("user", User);
        dbInfo.put("password", userPassDB);
        try(Connection conn = DriverManager.getConnection(URL, User, userPassDB)) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            //Statement stmt = conn.createStatement();
            setTime();
            setDate();
            id.retrieveUserInfo();
            PreparedStatement tranSacHis = conn.prepareStatement("INSERT INTO transactionhistory (idUsTH, Date, Time, Type, Value) VALUES(?,?,?,?,?)");
            tranSacHis.setString(1, id.USPFMLM[0]);
            tranSacHis.setString(2, hisOfTransac[0]);
            tranSacHis.setString(3, hisOfTransac[1]);
            tranSacHis.setString(4, type);
            tranSacHis.setString(5, value);
            
            
            // naka comment pano para hindi domoble ang data na ialalagay sa database
            tranSacHis.executeUpdate();

        } 
        //this will print if the connection has been fial to connect or there is something wrong in the database
        catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(connnectDBs.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    

    
//    public static void main(String[] args) {
//        historyTran test = new historyTran();
//        test.setTime();
//        System.out.println(test.hisOfTransac[0]);
//    }
    
}
