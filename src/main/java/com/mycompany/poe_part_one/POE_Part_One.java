/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poe_part_one;

import java.util.Scanner;

/**
 *
 * @author Student
 */
   


public class POE_Part_One {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Login user = new Login();
        user.checkUser();
        // User Input
        System.out.println("Enter username:");
        String username = input.nextLine();
        user.setUsername(username);
        user.checkUserName(username);
        
        System.out.println("Enter password");
        String password = input.nextLine();
        user.setPassword(password);
        user.checkPasswordComplexity(password);
        
        System.out.println("Enter cell phone number");
        String cell = input.nextLine();
        user.setCellNumber(cell);
        
        if (user.checkCellPhoneNumber(cell)) {
            System.out.println("successful");
        } else {
            System.out.println("uns");
        }
        // Register User
        String regMessage = user.registerUser(username, password, cell);
        System.out.println("\n--- Login ---");
        //Login Input
        System.out.println("Enter username:");
        String loginUser = input.nextLine();
        System.out.println("Enter Password:");
        String loginPass = input.nextLine();
        boolean loginStatus = user.loginUser(loginUser, loginPass);
        System.out.println(user.returnLoginStatus(loginStatus));
        input.close();
        
    
        System.out.println("unable to register, enter the correct details");
    }
}
        
        
        
     
    

    
                      
  
    
                        
                   
                
                
             
                
    

   
   
          
        
        
        
        
        
        
    

