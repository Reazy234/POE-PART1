/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poe_part_one;

/**
 *
 * @author Student
 */import java.util.Scanner;
   import java.util.regex.Pattern;

   public class Registration {
       
       private static String registeredUser = "";
       private static String registeredPass = "";
       
       public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);
           
           System.out.println("--- Register Your Account ---");
           System.out.print("Enter Username (max 5 chars, include '_'): ");
           String username = sc.nextLine();
           
           System.out.print("Enter Password: ");
           String password = sc.nextLine();
           
           System.out.print("Enter SA Phone Number: ");
           String phone = sc.nextLine();
           
           boolean validUser = Pattern.matches("^(?=.*_).{1,5}$", username);
           boolean validPhone = Pattern.matches("^0\\d{9}$", phone);
           
           if (validUser && validPhone) {
               registeredUser = username;
               registeredPass = password;
               System.out.println("Registration successful!");
           } else {
               System.out.println("Registration failed. Invalid username or phone number.");
               return;
           }
           
           System.out.println("\n--- Login to Your Account ---");
           System.out.print("Enter Username: ");
           String loginUser = sc.nextLine();
           
           System.out.print("Enter Password: ");
           String loginPass = sc.nextLine();
           
           if (!loginUser. equals(registeredUser) || !loginPass.equals(registeredPass)) {
           } else {
               System.out.println("Welcome " + registeredUser + ", it is great to see you again.");
           }
           } else static {
               System.out.println("Username or password incorrect, please check your details and try again.");
           }
           
           sc.close();
        }
      
          
           
        
           
       
   
    


