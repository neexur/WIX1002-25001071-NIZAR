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
public class Q6 {
    public static void main(String[] args) {
        System.out.printf("%-15s%-25s%-10s%-15s%8s%n", "ProductID", "Product Name", "Quantity", "PricePerUnit", "Total");
        
        String[][] productsArray = {};
        
        try (
            Scanner product = new Scanner(new File("product.txt"))
        ) {
            int productsAmount = 0;
            while (product.hasNextLine()) {
                product.nextLine();
                productsAmount++;
            }
            
            productsArray = new String[productsAmount][3];
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        try (
            Scanner product = new Scanner(new File("product.txt"))
        ) {
            int counter = 0;
            while (product.hasNextLine()) {
                String row = product.nextLine();
                productsArray[counter] = row.split(",");
                counter++;
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        try (
            Scanner order = new Scanner(new File("order.txt"));
        ) {
            while (order.hasNextLine()) {
                String[] rowArray = order.nextLine().split(",");
                
                String productID = rowArray[1];
                String productName = "";
                int quantity = Integer.parseInt(rowArray[2]);
                double pricePerUnit = 0;
                
                for (String[] productRow : productsArray) {
                    if (productID.equals(productRow[0])) {
                        productName = productRow[1];
                        pricePerUnit = Double.parseDouble(productRow[2]);
                        break;
                    }
                }
                
                double total = quantity * pricePerUnit;
                
                System.out.printf("%-15s%-25s   %-7s    %-11.2f%8.2f%n", productID, productName, quantity, pricePerUnit, total);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
