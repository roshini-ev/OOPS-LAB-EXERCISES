import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.*;

interface RemoteInterface extends Remote {
    String processRequest(String clientId, int duration) throws RemoteException;
}

class Implementation extends UnicastRemoteObject implements RemoteInterface {
    public Implementation() throws RemoteException {
        super();
    }

    @Override
    public String processRequest(String clientId, int duration) throws RemoteException {
        System.out.println(Thread.currentThread().getName() + " Processing " + clientId);
        try {
            Thread.sleep(duration);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "Request completed";
    }
}

class RMIServer {
    public static void startServer() {
        try {
            RemoteInterface obj = new Implementation();
            LocateRegistry.createRegistry(1099);
            Naming.rebind("TaskServer", obj);
            System.out.println("RMI Server is running...");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("Name: M.Varsha");
            System.out.println("Reg. no: 2117250020493");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("Name: VivakaRoshini.P");
            System.out.println("Reg. no: 2117250020520");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class RMIClient {
    public static void runClient(String host, String clientId, int duration) {
        try {
            RemoteInterface obj = (RemoteInterface) Naming.lookup("rmi://" + host + ":1099/TaskServer");
            System.out.println(clientId + ": Request sent");
            String result = obj.processRequest(clientId, duration);
            System.out.println(clientId + ": " + result);
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("Name: M.Varsha");
            System.out.println("Reg. no: 2117250020493");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("Name: VivakaRoshini.P");
            System.out.println("Reg. no: 2117250020520");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        } catch (Exception e) {
            System.out.println("Client error: " + e);
        }
    }
}

/**
 * Question 11: Java RMI Client-Server Task Processor
 * Combines RemoteInterface, Implementation, RMIServer, and RMIClient into a single Main.java.
 * Usage:
 *   java Main server                 -> Starts RMI Server on port 1099
 *   java Main client [id] [ms]       -> Connects to RMI Server and sends a request
 *   java Main                        -> Runs a self-contained localhost server + client demo
 */
public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length > 0 && args[0].equalsIgnoreCase("server")) {
            RMIServer.startServer();
            return;
        }
        if (args.length > 0 && args[0].equalsIgnoreCase("client")) {
            String clientId = args.length > 1 ? args[1] : "Client-10";
            int duration = args.length > 2 ? Integer.parseInt(args[2]) : 2000;
            RMIClient.runClient("localhost", clientId, duration);
            return;
        }

        // Default self-contained localhost demo
        RMIServer.startServer();
        RMIClient.runClient("localhost", "Client-1", 500);
        System.exit(0);
    }
}
