/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abah
 */
public class Q5 {
    public static void main(String[] args) {
        Connection c1 = new Connection();
        Connection.displayConnections();
        c1.disconnect();
        Connection c2 = new Connection();
        Connection c3 = new Connection();
        Connection.displayConnections();
        c3.disconnect();
        Connection.displayConnections();
    }
}

class Connection {
    private static int connections = 0;
    
    public Connection() {
        connections++;
    }
    
    public void disconnect() {
        if (connections > 0) connections--;
    }
    
    public static void displayConnections() {
        System.out.println("Connections: " + connections);
    }
}