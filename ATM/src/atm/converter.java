/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atm;

/**
 *
 * @author Acer
 */
public class converter {
    
    String convertedEmail; // New instance variable
    String lowerCasing; // New instance variable

    public String convertEmail(String input) {
        int atIndex = input.indexOf('@');
        if (atIndex != -1) {
            String username = input.substring(0, atIndex);
            String domain = input.substring(atIndex + 1).toLowerCase();
            convertedEmail = username + "@" + domain; // Store the converted email
            return convertedEmail;
        }
        return input; // No "@" found, return as-is
    }
    
    public String lowerCasing(String input) {
        
        lowerCasing = input.toLowerCase();
        
        return lowerCasing;
        
    }

    // Other methods or fields can go here
}
