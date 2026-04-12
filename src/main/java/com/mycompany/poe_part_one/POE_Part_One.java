/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poe_part_one;

/**
 *
 * @author Student
 */import java.util.Scanner;
   


public class POE_Part_One {

    public static void main(String[] args) 
    {
        try (Scanner input = new Scanner(System.in)) {
            String username;
            String password = null;
            String cellNumber;
            
            String regex = "^(\\+27|0)[6-8][0-9]{8}$";
            
            System.out.print("Enter username: ");
            username = input.nextLine();
            
            System.out.print("Enter South African cell number: ");
            cellNumber = input.nextLine();
            
            if (cellNumber.matches(regex))
            {
                System.out.println("\nAccount Created Successfully!");
                System.out.println("Username: " + username);
                System.out.println("Password: " + password);
                System.out.println("Cell Number: " + cellNumber);
            }
            else
            {
                System.out.println("Invalid South African cell phone number.");
            }
        }
    }
}
   
   
          
        
        
        
        
        
        
    

