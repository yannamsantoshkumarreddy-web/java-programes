import java.util.Scanner;

public class Discount {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter bill amount: ");
            double amount = sc.nextDouble();

            if (amount > 1000) {
                System.out.println("Discount is applicable.");
            }
            else {
                System.out.println("Discount is not applicable.");
            }
        }
    }
}