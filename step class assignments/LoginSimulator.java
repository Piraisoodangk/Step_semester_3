import java.util.Scanner;

public class LoginSimulator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String correctCode = "1234";

        boolean accessGranted = false;

        for (int i = 1; i <= 3; i++) {

            System.out.print("Enter access code: ");
            String code = sc.nextLine();

            if (code.equals(correctCode)) {
                System.out.println("Access granted on attempt " + i);
                accessGranted = true;
                break;
            }
        }

        if (!accessGranted) {
            System.out.println("Access denied — all attempts used");
        }

        sc.close();
    }
}