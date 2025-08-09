package task;
import java.util.Scanner;

public class Temperature{
    // Method to convert Celsius to Fahrenheit
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    // Method to convert Fahrenheit to Celsius
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nTemperature Converter");
            System.out.println("Choose conversion type:");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");
            System.out.println("3. Exit");
            System.out.print("Enter choice (1, 2 or 3): ");
            int choice = scanner.nextInt();

            double inputTemp, convertedTemp;

            switch (choice) {
                case 1:
                    System.out.print("Enter temperature in Celsius: ");
                    inputTemp = scanner.nextDouble();
                    convertedTemp = celsiusToFahrenheit(inputTemp);
                    System.out.println("Temperature in Fahrenheit: " + convertedTemp);
                    break;
                case 2:
                    System.out.print("Enter temperature in Fahrenheit: ");
                    inputTemp = scanner.nextDouble();
                    convertedTemp = fahrenheitToCelsius(inputTemp);
                    System.out.println("Temperature in Celsius: " + convertedTemp);
                    break;
                case 3:
                    System.out.println("Exiting program.");
                    scanner.close();
                    return; // exits the main method
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}