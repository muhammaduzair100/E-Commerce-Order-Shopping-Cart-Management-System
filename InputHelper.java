import java.util.Scanner;

public class InputHelper {

    private static Scanner input = new Scanner(System.in);

    public static int getInt(String message) {

        while (true) {
            System.out.print(message);

            if (input.hasNextInt()) {
                int value = input.nextInt();
                input.nextLine();
                return value;
            }

            System.out.println("Invalid input! Please enter a number.");
            input.nextLine();
        }
    }

    public static double getDouble(String message) {

        while (true) {
            System.out.print(message);

            if (input.hasNextDouble()) {
                double value = input.nextDouble();
                input.nextLine();
                return value;
            }

            System.out.println("Invalid input! Please enter a valid price.");
            input.nextLine();
        }
    }

    public static String getString(String message) {
        System.out.print(message);
        return input.nextLine();
    }
}