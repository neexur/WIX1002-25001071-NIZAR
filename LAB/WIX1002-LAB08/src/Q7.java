/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abah
 */
public class Q7 {
    public static void main(String[] args) {
        money m1 = new money(124.29);
        m1.getBills();
    }
}

class money {
    private int[] notes = new int[5];
    private int[] coins = new int[4];
    private double money;
    
    public money() {}
    
    public money(double amount) {
        money = Math.round(amount * 20.0)/20.0;
        System.out.println(money);
    }
    
    public void getBills() {
        double temp = money;
        System.out.println(temp);
        int[] notesV = {100, 50, 10, 5, 1};
        double[] coinsV = {.5, .2, .1, .05};
        
        for (int i = 0; i < notesV.length; i++) {
            while (temp >= notesV[i]) {
                temp -= notesV[i];
                notes[i]++;
            }
            
            System.out.println("RM" + notesV[i] + ": " + notes[i]);
        }
        for (int i = 0; i < coinsV.length; i++) {
            while (temp >= coinsV[i]) {
                temp -= coinsV[i];
                coins[i]++;
            }
            
            System.out.println("RM" + coinsV[i] + ": " + coins[i]);
        }
    }
}
