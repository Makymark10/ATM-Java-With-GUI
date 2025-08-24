/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atm;

/**
 *
 * @author Acer
 */
public class passAuthenticate {
    String Encrypted;
    
    public void ceasarChiperEncrypt(String inputPass) {
        CaesarChiper encryption = new CaesarChiper();
        Encrypted = encryption.cipher(inputPass, 3);
        Encrypted = encryption.toHex(Encrypted);
    }
}
