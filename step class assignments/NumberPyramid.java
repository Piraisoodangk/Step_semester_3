import java.util.Scanner;

public class NumberPyramid {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        for (int row = 1; row <= n; row++) {

            for (int column = 1; column <= row; column++) {
                System.out.print(row + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}