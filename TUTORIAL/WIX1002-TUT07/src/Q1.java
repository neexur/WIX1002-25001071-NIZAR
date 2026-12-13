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
public class Q1 {
    public static void main(String[] args) throws FileNotFoundException {
        // a
        PrintWriter out = new PrintWriter(new FileOutputStream("integer.txt"));
        Random r = new Random();
        
        for (int i = 0; i < 10; i++) {
            int n = r.nextInt(1001);
            out.println(n);
        }
        
        out.close();
        
        // b
        Scanner in = new Scanner(new File("integer.txt"));
        int max = Integer.MIN_VALUE;
        
        System.out.println("Integer in file:");
        while (in.hasNextInt()) {
            int n = in.nextInt();
            System.out.print(n + "\t");
            
            if (n > max) max = n;
        }
        System.out.println("\nMax number is " + max);
         
        // c
        PrintWriter outt = new PrintWriter(new FileOutputStream("integer.dat"));
        for (int i = 0; i < 10; i++) {
            int n = r.nextInt(1001);
            outt.println(n);
        }
        outt.close();
        
        // d
        in = new Scanner(new File("integer.dat"));
        int sum = 0, counter = 0;
        
        while (in.hasNextInt()) {
            int n = in.nextInt();
            sum += n;
            counter++;
            System.out.print(n + "\t");
        }
        
        System.out.println("\nAverage number is " + (double) sum/counter);
    }
}
