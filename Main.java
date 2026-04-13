import java.util.Scanner;

public class Main {
  public static void main(String[] args){
    Registration registration = new Registration();
    registration.Register();

    Scanner M = new Scanner(System.in);
    System.out.println("log in now");
    System.out.println("Insert Username");
    String loginUser = M.nextLine();
    System.out.println("Insert Password");
    String loginPass = M.nextLine();

    login login = new login(registration.Username, registration.Password,
            registration.firstName, registration.lastName);
    System.out.println(login.loginUser(loginUser, loginPass));
  }
}