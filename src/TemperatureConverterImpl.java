/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author eyob
 */

/*
 * Server-side implementation of the TemperatureConverter remote interface.
 */

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class TemperatureConverterImpl extends UnicastRemoteObject implements TemperatureConverter {

    public TemperatureConverterImpl() throws RemoteException {
        super();
    }

    @Override
    public double celsiusToFahrenheit(double celsius) throws RemoteException {
        return (celsius * 9.0 / 5.0) + 32;
    }

    @Override
    public double fahrenheitToCelsius(double fahrenheit) throws RemoteException {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }

    @Override
    public double celsiusToKelvin(double celsius) throws RemoteException {
        return celsius + 273.15;
    }

    @Override
    public double kelvinToCelsius(double kelvin) throws RemoteException {
        return kelvin - 273.15;
    }

    @Override
    public String getGreeting(String name) throws RemoteException {
        return "Hello " + name + ", welcome to the Enhanced Temperature Converter!";
    }
}
