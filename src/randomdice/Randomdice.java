/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package randomdice;
import javax.swing.*;
import javax.swing.JOptionPane;
/**
 *
 * @author Contributor
 */
public class Randomdice {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        int num = 0;
      //  double ez = 0.0;
      ////  ez = Double.parseDouble(JOptionPane.showInputDialog("Enter subject"));
        //System.out.println(ez);
     num = (int) (Math.random()*6+1);
        System.out.println(num);
        
        
        
        
        
        
        
    }
    
}
