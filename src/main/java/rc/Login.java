/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rc;

/**
 *
 * @author RC_Student_lab
 */
class Login {
    
    //Method to check the username
    public boolean checkUsername(String username){
        return username.length() <= 5 && username.contains("_");
    }
    
    //Method to check the password
    public boolean checkPasswordComplexity(String password){
        
        boolean hasLength = password.length() >= 8;
        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasNumbers = password.matches(".*[0-9].*");
        boolean hasSpecialCharacters = password.chars().anyMatch(c -> !Character.isLetterOrDigit(c));
        
        return hasLength && hasUppercase && hasNumbers && hasSpecialCharacters;
        
        
    }
    
    //Methods to check the password
    public boolean checkCellphoneNumber(String number){
        return number.length() == 12 && number.startsWith("+27") && number.matches(".*[0-9].*");
       

}
    //Method to check if the username, the password, and the cellphone number are correct
    public String registerUser(String username, String password, String numbers){
        boolean successUsername = checkUsername(username);
        boolean successPassword = checkPasswordComplexity(password);
        boolean successNumber = checkCellphoneNumber(numbers);
        
        if(!successUsername){
            return "Incorrect username";
        }
        if(!successPassword){
            return "Incorrect Password";
            
        }
        if(!successNumber){
            return "Incorrect Numbers";
        }
        
        return "Username, password, and cellnumber is correct";
    }
    
    //Logging in the user if the username and the password match the new password
    public boolean loginUser(String username, String password, String newUsername, String newPassword){
        boolean successLogin = newUsername.equals(username) && newPassword.equals(password);
        
        return successLogin;
    }
    
    //What the app shows when the user either has correct login details or not 
    public String returnLoginStatus(String username, String password, String newUsername, String newPassword){
        if(loginUser (username, password, newUsername, newPassword)){
            return "Correct login bafo";
            
        }else{
            return "Incorrect username or password";
        }
    }
}
