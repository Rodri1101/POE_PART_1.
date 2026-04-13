import java.util.Scanner;

public class Registration {

    public String Username;
    public String Password;
    public String PhoneNumber;
    public String firstName;
    public String lastName;

    public boolean checkUsername(String Username) { return Username.length()<=5 && Username.contains("_"); }

    public boolean checkPassword(String Password) {
        if (Password.length() < 8) return false;

        boolean hasUppercase = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (char c : Password.toCharArray()) {
            if (Character.isDigit(c)) hasDigit= true;
            if (Character.isUpperCase(c)) hasUppercase = true;
            if (Character.isLowerCase(c)) hasSpecial = true;
        }
        return hasDigit && hasSpecial && hasUppercase;
    }
    public boolean checkPhoneNumber(String PhoneNumber) { return PhoneNumber.matches("(\\+27{0}[0-9]{9})");}
    public void Register() {
        Scanner M = new Scanner(System.in);

        System.out.println("enter first name: ");
        firstName=M.nextLine();
        //Username
        do {
            System.out.println("Enter Username: ");
            Username=M.nextLine();
            if(!checkUsername(Username)){
                System.out.println("Invalid Username. Please retry");
            }
        }while (!checkUsername(Username));
        do {
            System.out.println("Enter phone number: ");
            PhoneNumber=M.nextLine();
            if(!checkPhoneNumber(PhoneNumber)){
                System.out.println("Invalid Phone Number. Please retry");
            }
        }while(checkPhoneNumber(PhoneNumber));

        //Password
        while (true){
            System.out.println("Enter your password: ");
            Password = M.nextLine();
            if (checkPassword(Password)){
                break;
            }
            else {
                System.out.println("Incorrect password.");
                System.out.println("Password should a Capital letter, Special character or digit.");
            }
        }
        System.out.println("Registration Successful");
    }
}




