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
import java.nio.charset.StandardCharsets;
public class Q3 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner in = new Scanner(System.in);
        System.out.print("Write a sentence: ");
        String sentence = in.nextLine();
        
        PrintWriter out = new PrintWriter(new FileOutputStream("data.txt"));
        
        StringBuilder binaryResult = new StringBuilder();

        for (byte b : sentence.getBytes(StandardCharsets.UTF_8)) {
            // & 0xFF converts signed byte (-128 to 127) to unsigned (0 to 255)
            String binary = String.format("%8s", Integer.toBinaryString(b & 0xFF))
                                  .replace(' ', '0');
            binaryResult.append(binary).append(" ");
        }
        
        out.println(binaryResult);
        out.close();
        
        Scanner inFile = new Scanner(new File("data.txt"));
        String binary = inFile.nextLine();
        
        System.out.println("\nFile content: ");
        System.out.println(binary);
        
        String cleanBinary = binary.replaceAll("\\s+", "");

        int byteCount = cleanBinary.length() / 8;
        byte[] bytes = new byte[byteCount];

        for (int i = 0; i < byteCount; i++) {
            String byteChunk = cleanBinary.substring(i * 8, (i + 1) * 8);
            bytes[i] = (byte) Integer.parseInt(byteChunk, 2);
        }

        String text = new String(bytes, StandardCharsets.UTF_8);
        System.out.println("\nThe sentence: ");
        System.out.println(text);
    }
}
