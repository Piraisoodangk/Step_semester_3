import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String correctPin = "4821";

        int attempts = 0;
        boolean success = false;

        while (attempts < 3 && !success) {

            System.out.print("Enter PIN: ");
            String pin = sc.nextLine();

            attempts++;

            if (pin.equals(correctPin)) {
                System.out.println("PIN accepted");
                success = true;
                break;
            }
        }

        if (!success) {
            System.out.println("Card blocked — too many incorrect attempts");
        }

        sc.close();
    }
}