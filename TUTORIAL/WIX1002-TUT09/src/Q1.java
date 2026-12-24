/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abah
 */
public class Q1 {
    public static void main(String[] args) {
        Student s = new Student();
        Teacher t = new Teacher();
    }
    
    public static boolean compare(Student s, Teacher t) {
        return s.getClass().equals(t.getClass());
    }
    
    public static boolean isClass(Student s) {
        return s instanceof Person;
    }
}

class Person {
    
}

class Teacher extends Person {
    
}

class Student extends Person {
    
}