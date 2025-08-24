/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atm;

/**
 *
 * @author Acer
 */
public class CaesarChiper {
    public String cipher(String message, int offset) {
        StringBuilder result = new StringBuilder();
        for (char character : message.toCharArray()) {
            if (character != ' ') {
                char newCharacter = (char) ('a' + (character - 'a' + offset) % 26);
                result.append(newCharacter);
            } else {
                result.append(character);
            }
        }
        return result.toString();
    }
    //this will encrypted in binary
//    public static String toBinary(String input) {
//        StringBuilder binaryMessage = new StringBuilder();
//        for (char character : input.toCharArray()) {
//            if (character != ' ') {
//                int asciiValue = character;
//                String binaryValue = Integer.toBinaryString(asciiValue);
//                binaryMessage.append(binaryValue);
//            }
//        }
//        return binaryMessage.toString();
//    }
    
    public String toHex(String input) {
        StringBuilder hexMessage = new StringBuilder();
        for (char character : input.toCharArray()) {
            if (character != ' ') {
                int asciiValue = character;
                String hexValue = Integer.toHexString(asciiValue);
                hexMessage.append(hexValue);
            }
        }
        return hexMessage.toString();
    }
        //this code is to try different encryption an testing it
//    public static void main(String[] args) {
//        String encryptedMessage = cipher("password123", 3);
//        System.out.println("Encrypted message: " + encryptedMessage);
//        
//        String binaryRepresentation = toBinary(encryptedMessage);
//        System.out.println("Binary representation: " + binaryRepresentation);
//        
//        String hexRepresentation = toHex(encryptedMessage);
//        System.out.println("Hexadecimal representation: " + hexRepresentation);
//    }
}
