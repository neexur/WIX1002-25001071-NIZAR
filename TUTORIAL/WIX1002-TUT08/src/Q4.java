/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abah
 */

import java.util.*;
public class Q4 {
    public static void main(String[] args) {
        Payment p1 = new Payment();
        p1.pay(123, "Nizar", "Debit", "tomorrow", "12/10");
    }
}

class Payment {
    public void pay(double amount) {
        System.out.println("Cash Payment: RM" + amount);
    }

    public void pay(double amount, String chequeNumber) {
        System.out.println("Cheque Payment: RM" + amount + " | Cheque No: " + chequeNumber);
    }

    public void pay(double amount, String cardHolderName, String cardType, String expirationDate, String validationCode) {
        System.out.println("Credit Card Payment: RM" + amount + " | Card Holder: " + cardHolderName + " | Card Type: " + cardType + " | Expiry: " + expirationDate + " | CVV: " + validationCode);
    }
}

class Payment_1 {
    private String type;
    
    public Payment_1(String type) {
        this.type = type;
    }
    
    public void pay() {
        Scanner in = new Scanner(System.in);
        
        if (this.type.equals("cash")) {
            int amount;
            System.out.print("Enter amount: ");
            amount = in.nextInt();
        } else if (this.type.equals("cheque")) {
            int amount, chequeNum;
            System.out.print("Enter amount: ");
            amount = in.nextInt();
            System.out.print("Enter cheque number: ");
            chequeNum = in.nextInt();
        } else if (this.type.equals("credit card")) {
            int amount;
            String cardHolderName, expirationDate, validationCode;
            System.out.print("Enter card holder name: ");
            cardHolderName = in.nextLine();
            System.out.print("Enter card expiration date: ");
            expirationDate = in.nextLine();
            System.out.print("Enter card validation code: ");
            validationCode = in.nextLine();
        } else System.out.println("Invalid payment method selected");
    }
}