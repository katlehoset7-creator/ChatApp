/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package rc;

import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class ChatApp {

    public static void main(String[] args) {
       String correctUsername;
       String correctPassword;
        Login logR = new Login();
        Scanner input = new Scanner(System.in);
        
        //Enter identity details
        System.out.println("Enter your identity name");
        String identityName = input.nextLine();
        System.out.println("Enter your surname");
        String surname = input.nextLine();
        
       //Enter login details
        System.out.println("Enter your username");
        String username = input.nextLine();
        System.out.println("Enter you password");
        String password = input.nextLine();
        System.out.println("Enza the cellphone numbers");
        String cellNumbers = input.nextLine();
        
        //Conditions
        if(logR.checkUsername(username) && logR.checkPasswordComplexity(password)){
            System.out.println(logR.registerUser(username, password, cellNumbers));
            System.out.println("Please enter the username you have logged in with");
            
            correctUsername = input.nextLine();
            System.out.println("Please enter the password you have logged in with" );
            correctPassword = input.nextLine();
            
            System.out.println(logR.returnLoginStatus(username, password, username, password));
            System.out.println("Welcome back " + identityName + surname);
        }else{
            System.out.println(logR.registerUser(username, password, cellNumbers));
        }
        
        
    }
}
