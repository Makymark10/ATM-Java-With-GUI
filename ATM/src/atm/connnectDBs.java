/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atm;

//import java.sql.Connection;
import java.sql.*;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.SQLException;
//import java.util.logging.Level;
import java.util.logging.*;
import java.util.*;

public class connnectDBs {
    tempStoreData id = new tempStoreData();
    String[] fullName = new String[3];
    double balance, loan;
    int userid; 
    String userName;
    String userPass;
    //testing if the connection in the database is connected/alined onto the signup form
    public void userDbEL(String email) {
        converter converted = new converter();
        
        //Connection con;
        PreparedStatement pst;
        String URL = "jdbc:mysql://localhost:3306/atm";
        String User = "root";
        String userPassDB = "admin123";
        
        Properties dbInfo = new Properties();
        dbInfo.put("user", User);
        dbInfo.put("password", userPassDB);
        try(Connection conn = DriverManager.getConnection(URL, User, userPassDB); //opt0
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery("SELECT * FROM userinfo")){
            Class.forName("com.mysql.cj.jdbc.Driver");
                        
            //Onther mehtod to get the connection of the Database if its connected
            //con = DriverManager.getConnection(URL, User, userPass); opt1
            //con = DriverManager.getConnection(URL, dbInfo);         opt2
            while(rs.next()) {
                  //Test if the connect and dta in a table is correct and connected
                    userName = rs.getString("userName");
                    userid = rs.getInt("iduserInfo");
                    fullName[0] = rs.getString("userLastName");
                    fullName[1] = rs.getString("userFirstName");
                    fullName[2] = rs.getString("userMiddleName");
//                    System.out.println(fullName[0]);
//                    System.out.println(fullName[1]);
//                    System.out.println(fullName[2]);
//                    System.out.println(userName);
                    
                    if(userName.equals(email)) {
                        //this wil temporary to retrieve all the information of the user
                        break;
                    }
                    //System.out.println(userName);
            }
            
            //System.out.println("Success");
        } 
        //this will print if the connection has been fial to connect or there is something wrong in the database
        catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(connnectDBs.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public void userDbPS(String pass) {
        passAuthenticate AU = new passAuthenticate();
        String URL = "jdbc:mysql://localhost:3306/atm";
        String User = "root";
        String userPassDB = "admin123";
        
        Properties dbInfo = new Properties();
        dbInfo.put("user", User);
        dbInfo.put("password", userPassDB);
        try(Connection conn = DriverManager.getConnection(URL, User, userPassDB); //opt0
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery("SELECT * FROM pincode")){
            Class.forName("com.mysql.cj.jdbc.Driver");
                        
            while(rs.next()) {
                userPass = rs.getString("pinKey");

                if(userPass.equals(pass)) {
                    break;
                }
            }
        } 
        //this will print if the connection has been fial to connect or there is something wrong in the database
        catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(connnectDBs.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    //this will use to check and create a temp file for the user while the program is runn and to i dentify the name of the user that have been logged in
    public void userDBLg(String Email) {
        converter converted = new converter();
        
        //Connection con;
        String URL = "jdbc:mysql://localhost:3306/atm";
        String User = "root";
        String userPassDB = "admin123";
        
        Properties dbInfo = new Properties();
        dbInfo.put("user", User);
        dbInfo.put("password", userPassDB);
        try(Connection conn = DriverManager.getConnection(URL, User, userPassDB); //opt0
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery("SELECT * FROM userinfo")){
            Class.forName("com.mysql.cj.jdbc.Driver");
                        
            //Onther mehtod to get the connection of the Database if its connected
            //con = DriverManager.getConnection(URL, User, userPass); opt1
            //con = DriverManager.getConnection(URL, dbInfo);         opt2
            while(rs.next()) {
                  //Test if the connect and dta in a table is correct and connected
                    userName = rs.getString("userName");
                    userid = rs.getInt("iduserInfo");
                    fullName[0] = rs.getString("userLastName");
                    fullName[1] = rs.getString("userFirstName");
                    fullName[2] = rs.getString("userMiddleName");
//                    System.out.println(fullName[0]);
//                    System.out.println(fullName[1]);
//                    System.out.println(fullName[2]);
//                    System.out.println(userName);
                    
                    if(userName.equals(Email)) {
                        break;
                    }
                    //System.out.println(userName);
            }
            
            //System.out.println("Success");
        } 
        //this will print if the connection has been fial to connect or there is something wrong in the database
        catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(connnectDBs.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        //this wil temporary to retrieve all the information of the user
        id.addUserInfo(String.valueOf(userid));                
        for (int i = 0; i < 3; i++) {
            id.addUserInfo(String.valueOf(fullName[i]));
        }
    }
    
    //retrieving the current balance
    public void retrieveAccMoney() {
        id.retrieveUserInfo();
        String URL = "jdbc:mysql://localhost:3306/atm";
        String User = "root";
        String userPassDB = "admin123";
        
        Properties dbInfo = new Properties();
        dbInfo.put("user", User);
        dbInfo.put("password", userPassDB);
        try(Connection conn = DriverManager.getConnection(URL, User, userPassDB); //opt0
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery("SELECT * FROM moneybalance WHERE idmoneyBalance =" + id.USPFMLM[0])){
            Class.forName("com.mysql.cj.jdbc.Driver");
                
            while(rs.next()) {
               balance = rs.getDouble("balanceACC");
               //test if the recieving the data
               //System.out.println("Balance: " + balance);   
            }
        } 
        //this will print if the connection has been fial to connect or there is something wrong in the database
        catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(connnectDBs.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    //minus and update the new current balance
    public void retrieveAMMinus(double withDMoney) {
        String URL = "jdbc:mysql://localhost:3306/atm";
        String User = "root";
        String userPassDB = "admin123";
        
        Properties dbInfo = new Properties();
        dbInfo.put("user", User);
        dbInfo.put("password", userPassDB);
        try(Connection conn = DriverManager.getConnection(URL, User, userPassDB)) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            //Statement stmt = conn.createStatement();
            id.retrieveUserInfo();
            retrieveAccMoney();
            double result = balance - withDMoney;
            PreparedStatement accBalance = conn.prepareStatement("UPDATE moneybalance SET balanceACC = ? WHERE idmoneyBalance = ?");
            accBalance.setDouble(1, result);
            accBalance.setInt(2, Integer.parseInt(id.USPFMLM[0]));
            //this line of code below is to update the current balnce to the new one
            accBalance.executeUpdate();
        } 
        //this will print if the connection has been fial to connect or there is something wrong in the database
        catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(connnectDBs.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    //plus and update the new current balance
    public void retrieveAMPlus(double withDMoney) {
        String URL = "jdbc:mysql://localhost:3306/atm";
        String User = "root";
        String userPassDB = "admin123";
        
        Properties dbInfo = new Properties();
        dbInfo.put("user", User);
        dbInfo.put("password", userPassDB);
        try(Connection conn = DriverManager.getConnection(URL, User, userPassDB)) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            //Statement stmt = conn.createStatement();
            id.retrieveUserInfo();
            retrieveAccMoney();
            double result = balance + withDMoney;
            PreparedStatement accBalance = conn.prepareStatement("UPDATE moneybalance SET balanceACC = ? WHERE idmoneyBalance = ?");
            accBalance.setDouble(1, result);
            accBalance.setInt(2, Integer.parseInt(id.USPFMLM[0]));
            //this line of code below is to update the current balnce to the new one
            accBalance.executeUpdate();
        } 
        //this will print if the connection has been fial to connect or there is something wrong in the database
        catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(connnectDBs.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    //retrieving the current balance
    public void retrieveSavingAcMoney() {
        id.retrieveUserInfo();
        String URL = "jdbc:mysql://localhost:3306/atm";
        String User = "root";
        String userPassDB = "admin123";
        
        Properties dbInfo = new Properties();
        dbInfo.put("user", User);
        dbInfo.put("password", userPassDB);
        try(Connection conn = DriverManager.getConnection(URL, User, userPassDB); //opt0
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery("SELECT * FROM moneysaving WHERE idmoneySaving =" + id.USPFMLM[0])){
            Class.forName("com.mysql.cj.jdbc.Driver");
                
            while(rs.next()) {
               balance = rs.getDouble("moneySavingcol");
               //test if the recieving the data
               //System.out.println("Balance: " + balance);   
            }
        } 
        //this will print if the connection has been fial to connect or there is something wrong in the database
        catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(connnectDBs.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    //minus and update the new current balance of the Saving Account
    public void retrieveSavingMMinus(double withDMoney) {
        String URL = "jdbc:mysql://localhost:3306/atm";
        String User = "root";
        String userPassDB = "admin123";
        
        Properties dbInfo = new Properties();
        dbInfo.put("user", User);
        dbInfo.put("password", userPassDB);
        try(Connection conn = DriverManager.getConnection(URL, User, userPassDB)) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            //Statement stmt = conn.createStatement();
            id.retrieveUserInfo();
            retrieveSavingAcMoney();
            double result = balance - withDMoney;
            PreparedStatement accBalance = conn.prepareStatement("UPDATE moneysaving SET moneySavingcol = ? WHERE idmoneySaving = ?");
            accBalance.setDouble(1, result);
            accBalance.setInt(2, Integer.parseInt(id.USPFMLM[0]));
            //this line of code below is to update the current balnce to the new one
            accBalance.executeUpdate();
        } 
        //this will print if the connection has been fial to connect or there is something wrong in the database
        catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(connnectDBs.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    //Plus and update the new current balance of the Saving Account
    public void retrieveSavingMPlus(double withDMoney) {
        String URL = "jdbc:mysql://localhost:3306/atm";
        String User = "root";
        String userPassDB = "admin123";
        
        Properties dbInfo = new Properties();
        dbInfo.put("user", User);
        dbInfo.put("password", userPassDB);
        try(Connection conn = DriverManager.getConnection(URL, User, userPassDB)) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            //Statement stmt = conn.createStatement();
            id.retrieveUserInfo();
            retrieveSavingAcMoney();
            double result = balance + withDMoney;
            PreparedStatement accBalance = conn.prepareStatement("UPDATE moneysaving SET moneySavingcol = ? WHERE idmoneySaving = ?");
            accBalance.setDouble(1, result);
            accBalance.setInt(2, Integer.parseInt(id.USPFMLM[0]));
            //this line of code below is to update the current balnce to the new one
            accBalance.executeUpdate();
        } 
        //this will print if the connection has been fial to connect or there is something wrong in the database
        catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(connnectDBs.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    //retrieving the current loan balance
    public void retrievingLoanBalance() {
        id.retrieveUserInfo();
        String URL = "jdbc:mysql://localhost:3306/atm";
        String User = "root";
        String userPassDB = "admin123";
        
        Properties dbInfo = new Properties();
        dbInfo.put("user", User);
        dbInfo.put("password", userPassDB);
        try(Connection conn = DriverManager.getConnection(URL, User, userPassDB); //opt0
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery("SELECT * FROM loanbalance WHERE idloanBalance =" + id.USPFMLM[0])){
            Class.forName("com.mysql.cj.jdbc.Driver");
                
            while(rs.next()) {
               loan = rs.getDouble("loan");
            }
        } 
        //this will print if the connection has been fial to connect or there is something wrong in the database
        catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(connnectDBs.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    //Plus and update the new current balance of the loan
    public void retrievingLnBalPlus(double loanPay) {
        String URL = "jdbc:mysql://localhost:3306/atm";
        String User = "root";
        String userPassDB = "admin123";
        
        Properties dbInfo = new Properties();
        dbInfo.put("user", User);
        dbInfo.put("password", userPassDB);
        try(Connection conn = DriverManager.getConnection(URL, User, userPassDB)) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            //Statement stmt = conn.createStatement();
            id.retrieveUserInfo();
            retrievingLoanBalance();
            double result = loan + loanPay;
            PreparedStatement accBalance = conn.prepareStatement("UPDATE loanbalance SET loan = ? WHERE idloanBalance = ?");
            accBalance.setDouble(1, result);
            accBalance.setInt(2, Integer.parseInt(id.USPFMLM[0]));
            //this line of code below is to update the current balnce to the new one
            accBalance.executeUpdate();
        } 
        //this will print if the connection has been fial to connect or there is something wrong in the database
        catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(connnectDBs.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    //minus and update the new current balance of the loan
    public void retrievingLnBalMinus(double loanPay) {
        String URL = "jdbc:mysql://localhost:3306/atm";
        String User = "root";
        String userPassDB = "admin123";
        
        Properties dbInfo = new Properties();
        dbInfo.put("user", User);
        dbInfo.put("password", userPassDB);
        try(Connection conn = DriverManager.getConnection(URL, User, userPassDB)) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            //Statement stmt = conn.createStatement();
            id.retrieveUserInfo();
            retrievingLoanBalance();
            double result = loan - loanPay;
            PreparedStatement accBalance = conn.prepareStatement("UPDATE loanbalance SET loan = ? WHERE idloanBalance = ?");
            accBalance.setDouble(1, result);
            accBalance.setInt(2, Integer.parseInt(id.USPFMLM[0]));
            //this line of code below is to update the current balnce to the new one
            accBalance.executeUpdate();
        } 
        //this will print if the connection has been fial to connect or there is something wrong in the database
        catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(connnectDBs.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
