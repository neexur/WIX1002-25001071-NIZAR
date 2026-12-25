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
public class Q2 {
    public static void main(String[] args) {
        Student Aiman = new Student("Aiman", "Male", "20 February 2027", "course.txt");
        
        Aiman.display();
    }
}

class PersonProfile {
    protected String name, gender, dateOfBirth;
    
    public PersonProfile(String n, String g, String bd) {
        name = n;
        gender = g;
        dateOfBirth = bd;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("Date of birth: " + dateOfBirth);
    }
}

class Student extends PersonProfile {
    private String[] courseCode;
    private int semester;
    private double[] mark;
    private String fileName;

    public Student(String n, String g, String bd, String fileName) {
        super(n, g, bd);
        this.fileName = fileName;
    }

    public String getGrade(double mark) {
        if (mark >= 85) {
            return "A";
        } else if (mark >= 75) {
            return "A-";
        } else if (mark >= 70) {
            return "B+";
        } else if (mark >= 65) {
            return "B";
        } else if (mark >= 60) {
            return "B-";
        } else if (mark >= 55) {
            return "C+";
        } else if (mark >= 50) {
            return "C";
        } else if (mark >= 45) {
            return "D";
        } else if (mark >= 35) {
            return "E";
        } else {
            return "F";
        }
    }
    
    @Override
    public void display() {
        super.display();
        
        try (Scanner lineCheck = new Scanner(new File(fileName))) {
            int line = 0;
            while (lineCheck.hasNextLine()) {
                lineCheck.nextLine();
                line++;
            }
            courseCode = new String[line];
            mark = new double[line];
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        try (Scanner in = new Scanner(new File(fileName))) {
            int line = 1;
            while (in.hasNextLine()) {
                int courseIndex = 0, markIndex = 0;
                String t = in.nextLine();
                
                switch (line%5) {
                    case 1:
                        courseCode[courseIndex] = t;
                        break;
                    case 4: 
                        semester = Integer.parseInt(t);
                        break;
                    case 5:
                        mark[markIndex] = Double.parseDouble(t);
                        break;
                }
                
                line++;
                courseIndex++;
                markIndex++;
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        for (int i = 0; i < courseCode.length; i++) {
            System.out.printf("$s : $d", courseCode[i], mark[i]);
        }
    }
}
