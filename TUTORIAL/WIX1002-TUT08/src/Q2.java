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
        Digit d1 = new Digit(4567);
        
        d1.displayM();
    }
}

class Digit {
    private int num;
    
    public Digit (int n) {
        num = n;
    }
    
    public int digitMultiplication() {
        int result = 1, temp = num;
        
        while (temp > 0) {
            result *= temp%10;
            temp /= 10;
        }
        
        return result;
    }
    
    public void displayM() {
        System.out.println(digitMultiplication());
    }
}
