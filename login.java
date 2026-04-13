import java.util.Scanner;
public class login {
    private final String userName;
    private final String Password;
    private final String firstName;
    private final String lastName;

// Constructor
    public login(String userName, String Password, String firstName, String lastName) {
      this.userName=userName;
      this.Password=Password;
      this.firstName=firstName;
      this.lastName=lastName;
    }
    //Method to Attempt Login
    public String loginUser(String enteredUsername, String enteredPassword) {
        if(enteredUsername.equals(this.userName)&&enteredPassword.equals(this.Password)) {
            return "Welcome" + " "+ firstName+" "+lastName+" "+"Its good to see you again";
        }else{
            return "Username or Password is incorrect. Please try again";
        }
    }
}

