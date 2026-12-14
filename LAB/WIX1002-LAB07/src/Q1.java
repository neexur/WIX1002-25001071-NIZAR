/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abah
 */

import java.util.*;
import java.io.*;
public class Q1 {
    public static void main(String[] args) {
        String[][] courseInfo = {
            {"WXES1116","Programming I"},
            {"WXES1115","Data Structure"},
            {"WXES1110","Operating System"},
            {"WXES1112","Computing Mathematics I"}
        };
        
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("coursename.dat"))) {
            for (String[] course : courseInfo) {
                out.writeUTF(course[0]);
                out.writeUTF(course[1]);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        Scanner in = new Scanner(System.in);
        System.out.print("Enter course code: ");
        String cc = in.nextLine().trim();
        
        boolean found = false;
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream("coursename.dat"))) {
            while (true) {
                String code = input.readUTF();
                String name = input.readUTF();
                
                if (code.equalsIgnoreCase(cc)) {
                    System.out.println("Course Namae: " + name);
                    found = true;
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        if (!found) System.out.println("Course not found");
    }
}