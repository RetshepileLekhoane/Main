/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

/**
 *
 * @author Student
 */import java.util.Scanner;
 
public class Main { 

    public static void main(String[] args) { 

        Scanner input = new Scanner(System.in); 
        
        Login user = new Login(); 

        String firstname; 
        String username; 
        String password; 
        String cellphone; 
        String message;
        
        //-----Registration Loop------
        do { 
            System.out.println("\n=== Registration ==="); 
            System.out.print("Enter firstname: "); 
            firstname = input.nextLine(); 

           
            System.out.print("Enter lastname: "); 
            String lastname = input.nextLine(); 
 

            System.out.print("Enter username: "); 
            username = input.nextLine(); 

            System.out.print("Enter password: "); 
            password = input.nextLine(); 


            System.out.print("Enter cellphone number (+27...): "); 
            cellphone = input.nextLine(); 

            message = user.registerUser(firstname, username, password, cellphone); 
            System.out.println(message); 

  
        } while (!message.equals("User successfully registered.")); 

  
        //-----LOGIN------ 
        int attempts = 0; 
        boolean status = false; 

        while (attempts < 3 && !status) { 

            System.out.println("\n=== Login ==="); 
 
            System.out.print("Enter username: "); 
            String loginUser = input.nextLine(); 

            System.out.print("Enter password: "); 
            String loginPass = input.nextLine(); 

  

            status = user.loginUser(loginUser, loginPass); 
            System.out.println(user.returnLoginStatus(status)); 
            attempts++;

            if (!status && attempts < 3) { 
                System.out.println("Attempts left: " + (3 - attempts)); 

            } 
        } 

        // If all the attempts are used lock the account 
        if (!status) { 
            System.out.println("Too many failed attempts. Account locked."); 
        } 
        input.close(); 

    } 

} 