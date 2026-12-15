/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abah
 */

import java.io.*;
import java.util.*;
//public class Q3 {
    public static void main(String[] args) {
        String[] text = {
            "Hello world",
            "This is another sentence",
            "I hate programming",
            "I need more sleep"
        };
        
        try (PrintWriter out = new PrintWriter(new FileOutputStream("normal.txt"))) {
            for (String t: text) out.println(t);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        try (Scanner in = new Scanner(new File("normal.txt"))) {
            PrintWriter outr = new PrintWriter(new FileOutputStream("reverse.txt"));
            while (in.hasNextLine()) {
                String t = in.nextLine();
                String reversed = "";
                for (int i=t.length()-1; i>=0; i--) reversed += t.charAt(i);
                outr.println(reversed);
            }
            outr.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
