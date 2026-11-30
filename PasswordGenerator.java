import java.security.SecureRandom;
import java.util.Scanner;

public class PasswordGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SecureRandom random = new SecureRandom();

        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "abcdefghijklmnopqrstuvwxyz"
                + "0123456789"
                + "@#$%&!";

        System.out.println("================================");
        System.out.println("   SMART PASSWORD GENERATOR");
        System.out.println("================================");

        int length = 16;
        String password = "";

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            password += characters.charAt(index);
        }

        System.out.println("Your Password: " + password);
        System.out.println("Password Generated Successfully!");

        sc.close();
    }
}
  
