/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atm;

import java.util.*;
import java.sql.*;
import java.util.logging.*;

/**
 *
 * @author Acer
 */
public class sInputDataToDBs {
    
    String[] UserInfo = new String[8];
//    double moneyB = 0, savingsB = 0, loanB = 0;
    double ln = 0, svcB, cB;
    
    
    public void UserInfo() {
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
            
            PreparedStatement UI = conn.prepareStatement("INSERT INTO userinfo (userLastName, userFirstName, userMiddleName, userName) VALUES(?,?,?,?)");
            UI.setString(1, UserInfo[4]);
            UI.setString(2, UserInfo[2]);
            UI.setString(3, UserInfo[3]);
            UI.setString(4, UserInfo[1]);
            PreparedStatement pinCode = conn.prepareStatement("INSERT INTO pincode (pinKey) VALUES (?)");
            pinCode.setString(1, UserInfo[0]);
            PreparedStatement moneyB = conn.prepareStatement("INSERT INTO moneybalance (balanceACC) VALUES (?)");
            moneyB.setDouble(1, Double.parseDouble(UserInfo[5]));
            PreparedStatement moneySV = conn.prepareStatement("INSERT INTO moneysaving (moneySavingcol) VALUES (?)");
            moneySV.setDouble(1, svcB);
            PreparedStatement moneyln = conn.prepareStatement("INSERT INTO loanbalance (loan) VALUES (?)");
            moneyln.setDouble(1, ln);
            
            
            // naka comment pano para hindi domoble ang data na ialalagay sa database
            UI.executeUpdate();
            pinCode.executeUpdate();
            moneyB.executeUpdate();
            moneySV.executeUpdate();
            moneyln.executeUpdate();

        } 
        //this will print if the connection has been fial to connect or there is something wrong in the database
        catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(connnectDBs.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
