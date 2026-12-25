import java.net.*;
import java.io.*;
import java.util.Scanner;

class Server {
    public static void runServer() {
        try (ServerSocket ss = new ServerSocket(5000)) {
            System.out.println("Server started...");
            System.out.println("Server: Waiting for client...");

            while (true) {
                Socket s = ss.accept();
                System.out.println("Client Connected");

                BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                PrintWriter out = new PrintWriter(s.getOutputStream(), true);

                String msg = in.readLine();
                System.out.println("Server: Received: " + msg);
                out.println("Welcome Client");

                in.close();
                out.close();
                s.close();

                System.out.println("Server: Connection Closed");
                System.out.println("Server: Waiting for client...");
            }
        } catch (BindException e) {
            System.out.println("Port 5000 is already in use.");
        } catch (Exception e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }
}

class Client {
    public static void runClient(String host) {
        try (Socket s = new Socket(host, 5000);
             PrintWriter out = new PrintWriter(s.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
             Scanner sc = new Scanner(System.in)) {

            System.out.println("Client: Connected Successfully");
            System.out.print("Enter message: ");
            String msg = sc.nextLine();

            out.println(msg);
            System.out.println("Client: " + msg);

            String reply = in.readLine();
            if (reply != null) {
                System.out.println("Client: Reply: " + reply);
            }
        } catch (UnknownHostException e) {
            System.out.println("Unable to connect to the server.");
        } catch (ConnectException e) {
            System.out.println("Unable to connect to the server.");
        } catch (Exception e) {
            System.out.println("Connection Error.");
        }
        System.out.println("Client: Socket Closed");
    }
}

class IpAddress {
    public static void printLocalIp() {
        try {
            InetAddress ip = InetAddress.getLocalHost();
            System.out.println("Host Name : " + ip.getHostName());
            System.out.println("IP Address : " + ip.getHostAddress());
        } catch (Exception e) {
            System.out.println("Network Error");
        }
    }
}

/**
 * EXPERIMENT 15: TCP Socket Client-Server & Local IP Address Lookup
 * Combines Server, Client, and IpAddress into Main.java.
 * Usage:
 *   java Main server          -> Starts TCP server on port 5000
 *   java Main client [host]   -> Connects TCP client to host (default: localhost)
 *   java Main ip              -> Prints local host name and IP address
 *   java Main                 -> Prints local IP and runs a self-contained localhost demo
 */
public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length > 0 && args[0].equalsIgnoreCase("server")) {
            Server.runServer();
            return;
        }
        if (args.length > 0 && args[0].equalsIgnoreCase("client")) {
            String host = args.length > 1 ? args[1] : "localhost";
            Client.runClient(host);
            return;
        }
        if (args.length > 0 && args[0].equalsIgnoreCase("ip")) {
            IpAddress.printLocalIp();
            return;
        }

        // Default: show local IP and run a single-request localhost server+client demo
        IpAddress.printLocalIp();
        Thread serverThread = new Thread(() -> {
            try (ServerSocket ss = new ServerSocket(5000);
                 Socket s = ss.accept();
                 BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                 PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
                System.out.println("Server started...");
                System.out.println("Client Connected");
                String msg = in.readLine();
                System.out.println("Server: Received: " + msg);
                out.println("Welcome Client");
                System.out.println("Server: Connection Closed");
            } catch (Exception e) {
                System.out.println("Server Error: " + e.getMessage());
            }
        });
        serverThread.start();
        Thread.sleep(200);
        Client.runClient("localhost");
        serverThread.join();
    }
}
