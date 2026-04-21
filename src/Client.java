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

public class Client {
    public static void main(String[] args) {
        try {
            // Connect to registry on localhost, port 1099
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // Lookup the remote object
            TemperatureConverter converter = (TemperatureConverter) registry.lookup("TemperatureService");

            // Test data
            double celsius = 25.0;
            double fahrenheit = 77.0;

            // Invoke remote methods
            double resultF = converter.celsiusToFahrenheit(celsius);
            double resultC = converter.fahrenheitToCelsius(fahrenheit);

            // Display results (Feature 5)
            System.out.printf("%.2f°C = %.2f°F%n", celsius, resultF);
            System.out.printf("%.2f°F = %.2f°C%n", fahrenheit, resultC);
        } catch (Exception e) {
            System.err.println("Client error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
