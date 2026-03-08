import java.util.Scanner;

public class LoginSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int loginattempts = 0;

        while (loginattempts <= 4){
            System.out.print("Enter username:");
            String username = scanner.nextLine();
            System.out.print("Enter password:");
            String password = scanner.nextLine();

            if (loginattempts < 3){
                loginattempts++;
                System.out.println("Incorrect credentials. Try again. (Attempt " + loginattempts + ")");
            }
            else if (loginattempts ==3){
                System.out.println("Too many login attempts. PLease try again later.");
                loginattempts++;
            }
            else{
                System.out.println("Account locked. Please contact support.");
                break;
            }
        }
        scanner.close();
    }
}