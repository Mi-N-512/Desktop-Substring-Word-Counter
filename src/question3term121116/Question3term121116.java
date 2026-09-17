/*Contributor question 3 memo 21/02/19
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package question3term121116;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Question3term121116 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        int pos = -1;
        int andcount = 0;
        String word = "";
        
        
        
        
        do {
            
       
        
        
        word = JOptionPane.showInputDialog("Enter a word or a x to stop");
        
       pos = word.indexOf("and");
        if (pos >=0) {
            andcount = andcount +1;
        } else {
            
        }
 
         } while (!word.equalsIgnoreCase("x"));
        
        System.out.println("Number of words with and is " + andcount);
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
