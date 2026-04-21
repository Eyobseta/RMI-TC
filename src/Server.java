/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author eyob
 */
/*
 * RMI Server – creates registry, instantiates remote object, binds it.
 */

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    public static void main(String[] args) {
        try {
            // Create remote object
            TemperatureConverterImpl converter = new TemperatureConverterImpl();
            
            // Start RMI registry on default port 1099
            Registry registry = LocateRegistry.createRegistry(1099);
            
            // Bind the object with a name
            registry.rebind("TemperatureService", converter);
            
            System.out.println("=========================================");
            System.out.println("Temperature Converter Server is RUNNING.");
            System.out.println("RMI Registry bound at port 1099");
            System.out.println("Service name: TemperatureService");
            System.out.println("=========================================");
            System.out.println("Press Ctrl+C to stop the server.");
            
        } catch (Exception e) {
            System.err.println("[FATAL] Server failed to start: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}