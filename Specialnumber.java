import java.util.Scanner;

public class Specialnumber {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            int sum = 0;
            int temp = num;

            while (temp > 0) {
                int digit = temp % 10;
                sum = sum + digit;
                temp = temp / 10;
            }

            if (sum % 2 == 0) {
                System.out.println("It is a special number.");
            }
            else {
                System.out.println("It is not a special number.");
            }
        }
    }
}