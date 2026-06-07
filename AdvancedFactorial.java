import java.util.Scanner;

public class AdvancedFactorial {

    public static long factorial(int n) {

        if (n == 0 || n == 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    public static void showSteps(int n) {

        System.out.print("Calculation: ");

        for (int i = n; i >= 1; i--) {
            System.out.print(i);

            if (i != 1) {
                System.out.print(" x ");
            }
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n==============================");
            System.out.println(" ADVANCED FACTORIAL CALCULATOR ");
            System.out.println("==============================");
            System.out.println("1. Calculate Factorial");
            System.out.println("2. Exit");

            System.out.print("Choose Option: ");
            int choice = sc.nextInt();

            if (choice == 2) {
                System.out.println("Thank You!");
                break;
            }

            if (choice != 1) {
                System.out.println("Invalid Choice!");
                continue;
            }

            System.out.print("Enter Number: ");
            int number = sc.nextInt();

            if (number < 0) {
                System.out.println("Negative numbers are not allowed.");
                continue;
            }

            showSteps(number);

            long result = factorial(number);

            System.out.println("Factorial of " + number + " = " + result);
        }

        sc.close();
    }
}