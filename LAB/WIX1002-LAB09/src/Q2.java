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
    private int[] semester;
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
            int length = line/5;
            courseCode = new String[length];
            mark = new double[length];
            semester = new int[length];
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        try (Scanner in = new Scanner(new File(fileName))) {
            int line = 0;
            int courseIndex = 0, markIndex = 0, semesterIndex = 0;
            while (in.hasNextLine()) {
                String t = in.nextLine();
                switch (line%5) {
                    case 0:
                        courseCode[courseIndex] = t;
                        courseIndex++;
                        break;
                    case 3: 
                        semester[semesterIndex] = Integer.parseInt(t);
                        semesterIndex++;
                        break;
                    case 4:
                        mark[markIndex] = Double.parseDouble(t);
                        markIndex++;
                        break;
                }
                line++;
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println("Sem | Course Code |  Mark  | Grade");
        for (int i = 0; i < courseCode.length; i++) {
            System.out.printf("%-5d  %-13s %-7.2f   %-2s%n", semester[i], courseCode[i], mark[i], getGrade(mark[i]));
        }
    }
}
