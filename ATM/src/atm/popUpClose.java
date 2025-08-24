/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atm;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class popUpClose extends WindowAdapter {

    @Override
    public void windowClosing(WindowEvent e) {
        tempStoreData Erase = new tempStoreData();
        
        JFrame frame = (JFrame) e.getSource();
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        UIManager.put("OptionPane.messageFont", new Font("Sans serif", Font.PLAIN, 14));
        UIManager.put("OptionPane.buttonFont", new Font("Sans serif", Font.PLAIN, 12));
        UIManager.put("OptionPane.background", new Color(255, 255, 255));
        UIManager.put("Panel.background", new Color(255, 255, 255));
        UIManager.put("Button.background", new Color(255, 255, 255));
        UIManager.put("Button.foreground", new Color(0, 0, 0));
        
        //if you want to put some icon in the quit button
        Icon customIcon = new ImageIcon("path/to/your/icon.png"); 
        
        int response = JOptionPane.showConfirmDialog(
                frame, 
                "Are you sure you want to close the window?", 
                "Confirm Exit", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.PLAIN_MESSAGE//, customIcon
        );
        if (response == JOptionPane.YES_OPTION) {
            Erase.clearUserInfo();
            Erase.loanclear();
            frame.dispose();
        }
    }

    @Override
    public void windowOpened(WindowEvent e) {
        System.out.println("Window opened");
    }

    @Override
    public void windowClosed(WindowEvent e) {
        System.out.println("Window closed");
    }

    // Override other methods as needed
}
