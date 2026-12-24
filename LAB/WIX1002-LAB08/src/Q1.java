/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abah
 */

import java.util.*;
public class Q1 {
    public static void main(String[] args) {
        Number a = new Number();
        Number b = new Number(5);
        Number c = new Number(4, 50);
        
        a.display();
        b.display();
        c.display();
    }
}

class Number {
    private int[] numbers;
    
    private int[] randomInt(int amount, int max) {
        Random r = new Random();
        int[] result = new int[amount];
        
        for (int i = 0; i < amount; i++) result[i] = r.nextInt(max+1);
        
        return result;
    }
    
    public Number() {
        numbers = randomInt(10, 100);
    }
    
    public Number(int a) {
        numbers = randomInt(a, 100);
    }
    
    public Number(int a,int m) {
        numbers = randomInt(a, m);
    }
    
    public void display() {
        System.out.println(Arrays.toString(numbers) + "");
        
        String even = "", prime = "", square = "";
        int min = Integer.MAX_VALUE, max = -min;
        double average = 0;
        
        for (int n : numbers) {
            if (n%2 == 0) even += n + " ";
            
            if (n > 0) {
                int root = (int) Math.sqrt(n);
                if (root*root == n) square += n + " ";
            }
            
            if (n > max) max = n;
            if (n < min) min = n;
            
            average += n;
            
            boolean isPrime = n>1;
            for (int i = 2; i*i<=n; i++) {
                if (n%i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) prime += n + " ";
        }
        
        average /= numbers.length;
        
        System.out.println("Even: " + even);
        System.out.println("Prime: " + prime);
        System.out.println("Maximum: " + max);
        System.out.println("Miminum: " + min);
        System.out.println("Average: " + average);
        System.out.printf("Square: %.2f%n%n", average);
    }
}
