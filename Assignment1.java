/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.assignment1;
import java.util.Scanner;
/**
 *
 * @author Tumelo Mahape st10464247
 */
public class Assignment1 {
    public static void main(String[] args) {
     System.out.println("Welcome to Registration Page. Please Fill your Details Bellow to register");
        Scanner scanner = new Scanner(System.in);
        //Declarations
        String name = "";
        String surname = "";
        boolean isValid = false;
        String userN = "";
        String password = "";
        
        
        //INPUT Phase- I used a while loop to promt the user not to leave blank space and also meet certain conditions
        while(name.isEmpty()){
        System.out.println("Please Enter Your Name:");
        name = scanner.nextLine();
    }
        while(surname.isEmpty()){
        System.out.println("Please Enter your Surname:");
        surname = scanner.nextLine();
        }   
        
        //The username must contain a underscore and is not more than five charcters long
      while(!isValid) { 
        System.out.println("Please Enter your Username:");
        userN = scanner.nextLine();
        
        boolean lengthValid = userN.length() <= 5;
        boolean hasUnderscore = userN.contains("_");
        
        if (lengthValid && hasUnderscore){
            System.out.println("Username Successfully captured");
        } else {
            System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length");
        }
        if (userN.length() <= 5 && userN.contains("_")) {
            isValid = true;
        }
      } 
      while(true) {
          System.out.println("Please Create a Password, atleast 8 char long, one  uppercase letter, one number, one special charcater:");
          password = scanner.nextLine();
          
          boolean hasUpper = true;
          boolean hasDigit = true;
          boolean hasSpecial = true;
          boolean lengthValid = password.length() >= 8;
          
         
          
          if (password.length() >= 8 && hasUpper && hasDigit && hasSpecial ) {
              System.out.println("Password successfuly captured.");
              break;
          } else {
              System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special charcater.");
          }
         }
      boolean isPhoneValid = false;
      String countryCode = "+27"; // South African international code
      
      while (!isPhoneValid) {
          System.out.println("Plaese enter Phone Number (must start with " + countryCode + "):" );
          String phoneNum = scanner.nextLine();
          
          //to check if the number starts with the country code
          boolean hasCorrectCode = phoneNum.startsWith(countryCode);
          
          //calculating the length of the number
          int numberPartLength = phoneNum.length() - countryCode.length();
          boolean lengthValid = numberPartLength > 0 && numberPartLength <= 9;
          
          if (hasCorrectCode && lengthValid) {
              System.out.println("Cell phone number successfully added.");
              isPhoneValid = true;
          } else {
              System.out.println("Cell phone number incorrectly formatted or does not contain international code");
          }
          
      }
    //Once done with registration and all conditions are met the system will proceed to login.
    System.out.println("Registration Successful");
    System.out.println("*Login*");
    
    System.out.println("Enter your username you created:");
    String loginUserN = scanner.nextLine();
    
    System.out.println("Please enter password you created:");
    String loginPassword = scanner.nextLine();
    //checking if the username and the password are correct.
    if (loginUserN.equals(userN) && loginPassword.equals(password)) {
        System.out.println("Welcome " + name + " " + surname + ", it is great to see you again");
        } else {
        System.out.println("Username or password incorrect, please try again");
    }
    
         scanner.close();
   
 

        
    }

 }
       
   

