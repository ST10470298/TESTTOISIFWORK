/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arrayact1;
import javax.swing.*;
import java.util.Arrays;
/**
 *
 * @author lab_services_student
 */
public class ArrayAct1 {

    public static void main(String[] args) {

    int size = Integer.parseInt(JOptionPane.showInputDialog("Whats the array size?"));
    int[] nums = new int [size];
    int sum = 0;
    
        for (int i = 0; i < size; i++) {
            
            
            nums[i] = Integer.parseInt(JOptionPane.showInputDialog("Enter a number"));
        
            
        //Calculate the value for sum
            sum = sum + nums[i];
        }
        
        double average = (double)sum / size;
        
      JOptionPane.showMessageDialog(null, "Array elemaent: " + Arrays.toString(nums));
        
      Arrays.sort(nums);
      
      JOptionPane.showMessageDialog(null, " Array elements is ascending order: " + Arrays.toString(nums));
      
      JOptionPane.showMessageDialog(null, "The sum: " + sum + "\nAverage: " + average );
      
}
}