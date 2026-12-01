/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abah
 */

import java.util.*;
public class LABTASK06 {
    public static void main(String[] args) {
        String[] logs = {
            "dig1 8 1 5 1",
            "let1 art can",
            "dig2 3 6",
            "let2 own kit dig",
            "let3 art zero"
        };
        
        for (int i=0; i<logs.length-1; i++) {
            for (int j=i+1; j<logs.length; j++) {
                String l1 = logs[i].split(" ", 2)[1], 
                       l2 = logs[j].split(" ", 2)[1];
                
                int lexiCo = l1.compareTo(l2);
                
                if (!isLetter(l1) || !isLetter(l2)) continue;
                
                String temp = logs[i];
                if (lexiCo > 0) {
                    logs[i] = logs[j];
                    logs[j] = temp;
                } else if (lexiCo == 0) {
                    int lexiCoId = logs[i].split(" ", 2)[0].compareTo(logs[j].split(" ", 2)[0]);
                    
                    if (lexiCoId > 0) {
                        logs[i] = logs[j];
                        logs[j] = temp;
                    }
                }
            }
        }
        
        String[] tempLogs = logs.clone();
        int counter = 0;
        
        for (int i=0; i<tempLogs.length; i++) {
            if (isLetter(tempLogs[i].split(" ", 2)[1])) {
                System.out.println(logs[counter] + "\t" + tempLogs[i]);
                logs[counter] = tempLogs[i];
                counter++;
            }
        }
        
        for (int i=0; i<tempLogs.length; i++) {
            if (!isLetter(tempLogs[i].split(" ", 2)[1])) {
                logs[counter] = tempLogs[i];
                counter++;
            }
        }
        
        System.out.println(Arrays.toString(logs));
    }
    
    static boolean isLetter (String a) {
        return Character.isLetter(a.charAt(0));
    }
    
    static boolean lexicoFirst(String s1, String s2) {
        int length = Math.min(s1.length(), s2.length());
        
        for(int i=0; i<length; i++) {
            if (s1.charAt(i) < s2.charAt(i)) return true;
            if (s1.charAt(i) > s2.charAt(i)) return false;
        }
        
        return s1.length() <= s2.length();
    }
}
