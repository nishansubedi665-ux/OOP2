import java.util.Scanner;

public class LogicalOperatorCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        System.out.print("Enter third number: ");
        int num3 = sc.nextInt();

        if (num3 == (num1 + num2)) {
            System.out.println("Third number is the sum of first two numbers.");
        } else {
            System.out.println("Third number is NOT the sum.");
        }

        sc.close();
    }
}