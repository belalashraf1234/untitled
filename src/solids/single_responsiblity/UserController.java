package solids.single_responsiblity;

import solids.single_responsiblity.UserValidator.UserValidator;

public class UserController {
    private UserPresitience userPresitience=new UserPresitience();
    public String createUser(String name){
        String user=name;    
       UserValidator validator=new UserValidator(); 
       if(!validator.isValid(user)){
           return "User is not valid";
       } 
       userPresitience.saveUser(user);
       return "User is valid";
    }
 



}
