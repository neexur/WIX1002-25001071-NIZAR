/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abah
 */

import java.util.Scanner;
import java.net.URL;
import java.io.*;
import java.net.URLConnection;

public class Q2 {
    public static void main(String[] args) {
        try {
            URL u = new URL("Http://www.fsktm.um.edu.my");
            URLConnection cnn = u.openConnection();
            InputStream stream = cnn.getInputStream();
            Scanner in = new Scanner(stream);
            
            PrintWriter out = new PrintWriter(new FileOutputStream("index.htm"));
            while (in.hasNextLine()) {
                String line = in.nextLine();
                out.println(line);
            }
            
            in.close();
            out.close();
            System.out.println("Web page saved to index.html");
            
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
    }
}
