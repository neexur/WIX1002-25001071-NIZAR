/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abah
 */

import java.util.*;
public class Q5 {
    public static void main(String[] args) {
        Game g1 = new Game("Nizar");
        Game g2 = new Game();
        Game g3 = new Game();
        
        for (int i = 0; i < 30; i++) {
            g1.move();
            g2.move();
            g3.move();
        }
    }
}

class Game {
    private static int player = 1;
    private int score = 0;
    private String name;
    
    Game() {
        this("Player " + player);
    }
    
    Game(String name) {
        this.name = name;
        player++;
    }
    
    public void move() {
        Random r = new Random();
        int move = r.nextInt(6) + 1;
        
        System.out.println("Player " + name + " move: " + move + " (score: " + score + ")");
        score += move;
        
        if (score >= 100) System.out.println("Player " + name + " wins!");
    }
}