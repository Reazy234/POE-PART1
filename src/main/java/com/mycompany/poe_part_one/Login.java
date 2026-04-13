/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poe_part_one;

/**
 *
 * @author Student
 */

   public class Login {
       
       //Variables
       
       private String username;
       private String password;
       private String cellNumber;
       //Register user test
       private final String registeredUsername = "Rzy_9";
       private final String regiseteredPassword = "UnpegCaxiri93!";
       
       //Setters
       public void setUsername(String username) {
           this.username = username;
       }
       
       
       public void setPassword(String password) {
           this.password = password;
       }
       
       
       public void setCellNumber(String cellNumber) {
           this.cellNumber = cellNumber;
       }
       
       //Getters
       public String getUsername() {
           return username;
       }
       
       public String getPassword() {
           return password;
       }
       
       public String getCellnumber() {
           return cellNumber;
       }
       
       //Validation Methods
       //Username must contain"_" and max of 5 characters
       public boolean checkUsername(String username) {
           boolean check =false;
           if (username.contains("_") && username.length() <= 5) {
               System.out.println("Username successfully captured");
               check = true; 
           } else {
               System.out.println("Username is successfully formatted please ensure that your username contains an underscore and is not more than 5 characters");
               check = false;
           }
           
               return check;
       }
            //Pssword must be 8 or more characters,capital letter, number, and a special character
       public boolean checkPasswordComplexity(String password, boolean validate) { 
           boolean hasUpper = false;
           boolean hasNumber = false;
           boolean hasSpecial = false;
           if (password.length() >= 8) {
           }
           for (int i = 0; i < password.length(); i++) {
               char ch = password.charAt(i);
               
               if (Character.isUpperCase(ch)) {
                   hasUpper = true;
               } else if (Character.isDigit(ch)) {
                   hasSpecial = true;
               }
           }
           if (hasUpper && hasNumber && hasSpecial) {
               System.out.println("Password successfullly captured");
               validate=true;
               
               
           }else{
                System.out.println("Pssword successfully captured");
                validate=false;
           }
           
           return validate;
    } 
       
    public boolean checkCellPhoneNumber(String cell) {
        return cell.matches("^\\+27\\d(9)$");
    }
 //Register User
    public String registerUser(String username, String password, String cellNumber) {
       if(!checkUserName(username)){
           return "";
       }else if(!checkCellPhoneNumber(cellNumber)){
           return "";
       }
    return "registration successful";
    }
//Login
    
    public boolean loginUser(String username, String password) {
        return username.equals(getUsername()) && password.equals(getPassword());
    }
//Login Message
    
    public String returnLoginStatus(boolean loginStatus) {
        if (loginStatus) {
            return "Welcome" + getUsername() + ",it is great to see you again!";
        } else {
            return "Username or password incorrect,please try again.";
        }
    }

    boolean checkUserName(String username) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void checkUser() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void checkPasswordComplexity(String password) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
   } 
    
        
       
    
       
     
       
       
          
           
        
           
       
   
    


