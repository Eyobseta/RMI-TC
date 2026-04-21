# 🌡️ RMI Temperature Converter – Distributed Java Application

## 📌 Objective
To understand the basics of **Remote Method Invocation (RMI)** by building a simple client-server application where the client invokes methods on a remote server.

## 👥 Group Members (Group 6)
|No.|         Name               |    ID Number  | Section |
|---|----------------------------|---------------|         |
| 1 | Gebretnsae Weldegewergs    | Ugr/188168/16 |    2    |
| 2 | Shshay Beyene              | Ugr/188678/16 |    2    |
| 3 | Eyob Seta                  | ugr/188083/16 |    1    |
| 4 | Daniel Tekle               | ugr/187996/16 |    1    |
| 5 | Dawit Fisha                | ugr/188000/16 |    1    |
| 6 | Aklilu G.kidan             | ugr/187844/16 |    1    |
| 7 | Samuel Gebreslasie         | ugr/189955/16 |    2    |

**Submitted to:** Hailemariam G/abher  
**Date of Submission:** 21/04/2026 G.C.

## 🎯 Features
- Convert between **Celsius ↔ Fahrenheit**
- Convert between **Celsius ↔ Kelvin** (extra)
- Personalized **greeting message**
- **Interactive menu** for user-friendly operation
- Robust error handling and input validation

## 🧱 Technologies
- Java RMI (Remote Method Invocation)
- Java Standard Edition (JDK 8+)

## 📁 Project Structure
RMI-TemperatureConverter/
├── Source Packages/
│   ├── TemperatureConverter.java (Remote Interface)
│   ├── TemperatureConverterImpl.java (Implementation)
│   ├── Server.java (RMI Server)
│   └── Client.java (RMI Client)
├── README.md
└── .gitignore



## 🚀 How to Run

### 1. Compile all Java files
Open terminal in the `src/` folder and run:
```bash
javac *.java
2. Start the RMI Server
bash
java Server
You should see:


Temperature Converter Server is RUNNING.
RMI Registry bound at port 1099
3. Run the Client (in a new terminal)
bash
java Client
Follow the interactive menu to convert temperatures.

📸 Sample Output

Hello eyob, welcome to the Enhanced Temperature Converter!

========== TEMPERATURE CONVERTER ==========
1. Celsius → Fahrenheit
2. Fahrenheit → Celsius
3. Celsius → Kelvin
4. Kelvin → Celsius
0. Exit
Choose an option: 1
Enter temperature in Celsius: 25
Result: 25.00°C = 77.00°F
📚 RMI Concepts Demonstrated
Remote interface extending java.rmi.Remote

UnicastRemoteObject for exporting objects

RMI registry (LocateRegistry.createRegistry, rebind, lookup)

Stub generation and serialization

Distributed method invocation across JVMs

⚙️ Troubleshooting
Issue	Solution
Connection refused	Ensure the server is running before the client.
ClassNotFoundException	Compile all classes again.
Port already in use	Change port in both Server and Client.
SecurityException	Either remove security manager or configure policy file.
✅ Requirements Checklist
Remote interface with ≥2 methods (actually 5 methods)

Implementation on server side

Create and start RMI registry

Client looks up remote object and calls methods

Display results on client side

Extra: interactive menu, Kelvin conversion, error handling, README