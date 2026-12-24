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
        Animal Dog = new Animal(112.0, 1.34, 145.34234);
        Dog.display();
    }
}

class Organism {
    protected double size, growthRate;
    
    public Organism(double size, double growthRate) {
        this.size = size;
        this.growthRate = growthRate;
    }
}

class Animal extends Organism {
    private double eatingAmount;
    
    public Animal(double size, double growthRate, double eatingAmount) {
        super(size, growthRate);
        this.eatingAmount = eatingAmount;
    }
    
    public void display() {
        System.out.println("Initial Size: " + size);
        System.out.println("Growth Rate: " + growthRate);
        System.out.println("Eating Need: " + eatingAmount);
    }
}