/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atm;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

//this file will allow to POST, GET and DELETE

public class tempStoreData {
    String[] USPFMLM = new String[8];
    
    String filename = "C:\\Users\\Acer\\Desktop\\Java\\ATM\\temp\\tempfile.txt";
    String loanfile = "C:\\Users\\Acer\\Desktop\\Java\\ATM\\temp\\ln.txt";
    
    //Insert Data from the Temp File 
    public void addUserInfo(String userInfo) {
        try (FileWriter writer = new FileWriter(filename, true)) {
            writer.write(userInfo + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    //retrieved all the data inserted in tempFile
    public List<String> retrieveUserInfo() {
        List<String> userInfoList = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            for (int i = 0; (line = reader.readLine()) != null; i++) {
                userInfoList.add(USPFMLM[i] = line);
            }
//            while ((line = reader.readLine()) != null) {
//                userInfoList.add(line);
//            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return userInfoList;
    }
    
    public void loanAmount(String userInfo) {
        try (FileWriter writer = new FileWriter(loanfile, true)) {
            writer.write(userInfo + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
     //retrieved all the data inserted in tempFile
    public List<String> retrieveLoanAmount() {
        List<String> userInfoList = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(loanfile))) {
            String line;
            for (int i = 0; (line = reader.readLine()) != null; i++) {
                userInfoList.add(USPFMLM[i] = line);
            }
//            while ((line = reader.readLine()) != null) {
//                userInfoList.add(line);
//            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return userInfoList;
    }
    
    
    
   
    // clear all the data inserted in the tempfile
    public void clearUserInfo() {
        try (FileWriter writer = new FileWriter(filename)) {
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void loanclear() {
        try (FileWriter writer = new FileWriter(loanfile)) {
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}


