import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== SIMPLE CALCULATOR =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if(choice >= 1 && choice <= 4) {

                System.out.print("Enter first number: ");
                double num1 = sc.nextDouble();

                System.out.print("Enter second number: ");
                double num2 = sc.nextDouble();

                double result = 0;

                switch(choice) {

                    case 1:
                        result = num1 + num2;
                        System.out.println("Result = " + result);
                        break;

                    case 2:
                        result = num1 - num2;
                        System.out.println("Result = " + result);
                        break;

                    case 3:
                        result = num1 * num2;
                        System.out.println("Result = " + result);
                        break;

                    case 4:

                        if(num2 == 0) {
                            System.out.println("Division by zero is not allowed.");
                        }
                        else {
                            result = num1 / num2;
                            System.out.println("Result = " + result);
                        }

                        break;
                }

            }
            else if(choice == 5) {
                System.out.println("Calculator Closed.");
            }
            else {
                System.out.println("Invalid Choice.");
            }

        } while(choice != 5);

        sc.close();
    }
}
