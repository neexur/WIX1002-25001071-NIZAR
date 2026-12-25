/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abah
 */
public class Q2 {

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
    private double mark;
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
    }
}
