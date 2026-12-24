/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abah
 */
public class Q4 {
    public static void main(String[] args) {
        SugarPurchase a = new SugarPurchase("AE413", 12.5, 4, 1.4);
        a.display();
    }
}

class PurchaseSystem {
    protected String productCode;
    protected double price, totalPrice;
    protected int quantity;
    
    public PurchaseSystem(String productCode, double price, int quantity) {
        this.productCode = productCode;
        this.price = price;
        this.quantity = quantity;
    }
    
    public double getTotal() {
        totalPrice = price*quantity;
        return totalPrice;
    }
    
    public void display() {
        System.out.printf("Product %s is RM%.2f%n", productCode, getTotal());
    }
}

class SugarPurchase extends PurchaseSystem {
    double sugarWeight;
    
    public SugarPurchase(String productCode, double price, int quantity, double sugarWeight) {
        super(productCode, price, quantity);
        this.sugarWeight = sugarWeight;
    }
    
    @Override
    public double getTotal() {
        totalPrice = price*quantity*sugarWeight;
        return totalPrice;
    }
}