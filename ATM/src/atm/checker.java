/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atm;

import java.util.*;

/**
 *
 * @author Acer
 */
public class checker {
    converter convert = new converter();
    
    int detectWrong = 0;    
    
    public void checkUserName(String emailInput) {
        int findAt = emailInput.lastIndexOf('@');
        
        emailInput = convert.convertEmail(emailInput);
        if (emailInput.equals("")) {
            detectWrong = 1;
            //System.out.println("Please inpunt the Username");
        }
        else if (findAt == -1) {
            detectWrong = 2;
        }
        //this condition will will check/test if the the convertion of the email is correct
        //else {
            //this will converted the uppercase domain in the email txtfield in login form
            //convert.convertEmail(emailInput);
            //System.out.println("You Inputed: " + convert.convertedEmail);
        //}
        
    }
    
    public void checkPassW(String passInput) {
        int number = passInput.length();
        if (passInput.equals("")) {
            detectWrong = 3;
//            System.out.println("Please inpunt the Pass");
        } else if (number < 8) {
            detectWrong = 4;
        }
    }
    
    public void checkfullName(String fName, String mName, String lName) {
        if(fName.equals("") || mName.equals("") || lName.equals("")) {
            detectWrong = 5;
        } 
    }
    
    public void checkNumber(String input) {
        if (input.equals("")) {
            detectWrong = 6;
        } else {
            for (int i = 0; i < input.length(); i++) {
                if (!Character.isDigit(input.charAt(i))) {
                    detectWrong = 7;
                    break;
                }
            }
        }
    }


    
   
}
