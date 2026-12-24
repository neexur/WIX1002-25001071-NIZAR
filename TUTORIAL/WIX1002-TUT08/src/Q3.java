/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abah
 */
import java.util.*;
public class Q3 {
    public static void main(String[] args) {
        Coordinate z = new Coordinate(6, 7);
        z.setCoord(0, 3);
        z.displayCoord();
    }
}

class Coordinate {
    private int x, y;
    
    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public int[] getCoord() {
        return new int[] {this.x, this.y};
    }
    
    public void setCoord(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public void displayCoord() {
        System.out.println(Arrays.toString(getCoord()));
    }
}
