/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author eyob
 */

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            
            // Connect to RMI registry
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            
            // Lookup remote object
            TemperatureConverter converter = (TemperatureConverter) registry.lookup("TemperatureService");
            
            // Display greeting
            System.out.println(converter.getGreeting(System.getProperty("user.name")));
            
            Scanner scanner = new Scanner(System.in);
            int choice;
            double value, result;
            
            do {
                System.out.println("\n========== TEMPERATURE CONVERTER ==========");
                System.out.println("1. Celsius → Fahrenheit");
                System.out.println("2. Fahrenheit → Celsius");
                System.out.println("3. Celsius → Kelvin");
                System.out.println("4. Kelvin → Celsius");
                System.out.println("0. Exit");
                System.out.print("Choose an option: ");
                
                while (!scanner.hasNextInt()) {
                    System.out.print("Invalid input. Please enter a number: ");
                    scanner.next();
                }
                choice = scanner.nextInt();
                
                switch (choice) {
                    case 1:
                        System.out.print("Enter temperature in Celsius: ");
                        value = scanner.nextDouble();
                        result = converter.celsiusToFahrenheit(value);
                        System.out.printf("Result: %.2f°C = %.2f°F%n", value, result);
                        break;
                    case 2:
                        System.out.print("Enter temperature in Fahrenheit: ");
                        value = scanner.nextDouble();
                        result = converter.fahrenheitToCelsius(value);
                        System.out.printf("Result: %.2f°F = %.2f°C%n", value, result);
                        break;
                    case 3:
                        System.out.print("Enter temperature in Celsius: ");
                        value = scanner.nextDouble();
                        result = converter.celsiusToKelvin(value);
                        System.out.printf("Result: %.2f°C = %.2f K%n", value, result);
                        break;
                    case 4:
                        System.out.print("Enter temperature in Kelvin: ");
                        value = scanner.nextDouble();
                        result = converter.kelvinToCelsius(value);
                        System.out.printf("Result: %.2f K = %.2f°C%n", value, result);
                        break;
                    case 0:
                        System.out.println("Exiting... Thank you for using Temperature Converter!");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose 0-4.");
                }
            } while (choice != 0);
            
            scanner.close();
            
        } catch (Exception e) {
            System.err.println("[CLIENT ERROR] " + e.getMessage());
            System.err.println("Make sure the server is running on localhost:1099");
            e.printStackTrace();
        }
    }
}