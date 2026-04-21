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

public class Server {
    public static void main(String[] args) {
        try {
            TemperatureConverterImpl converter = new TemperatureConverterImpl();
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("TemperatureService", converter);
            System.out.println("Temperature Converter Server is running...");
            System.out.println("Registry bound at port 1099");
        } catch (Exception e) {
            System.err.println("Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}