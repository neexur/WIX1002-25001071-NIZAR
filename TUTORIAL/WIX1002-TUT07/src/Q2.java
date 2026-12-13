
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abah
 */

public class Q2 {
    public static void main(String[] args) {
        // a
        PrintWriter out = null;
        try {
            out = new PrintWriter(new FileOutputStream("d:\\data\\matrix.txt"));
        } catch (FileNotFoundException e) {
        }
        
        // b 
        try {
            PrintWriter outt = new PrintWriter(new FileOutputStream("data.txt"));
            outt.close();
        } catch (IOException e) {
            System.out.println("Problem with file output");
        }
        //IOException. While PrintWriter.close() does not throw a checked IOException itself, standard Java file I/O try-catch blocks for FileOutputStream / IOException require catching IOException (which covers both FileNotFoundException and general I/O errors), OR out is declared inside the try block so it cannot be closed in a finally block if an exception occurs before out.close().
        
        // c
        try {
            int num;
            ObjectInputStream a = new ObjectInputStream(new FileInputStream("data.dat"));
            num = a.readInt();
            a.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // d
        try {
            ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream("data.dat"));
            o.writeChar('A');
            o.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
