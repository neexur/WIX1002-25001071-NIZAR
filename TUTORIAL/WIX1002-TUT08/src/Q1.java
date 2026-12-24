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
        Student Nizar = new Student();
        Nizar.setContactNumber("0123456789");
        
//        Animal cat = new Animal("cat");
//        Number num = new Number(20, 40);
    }
}

class Student {
    private String contactNumber;
    
    public Student() {
        contactNumber = null;
    }
    
    public Student(String cn) {
        contactNumber = cn;
    }
    
    public String getContactNumber() {
        return contactNumber;
    }
    public void setContactNumber(String cn) {
        contactNumber = cn;
    }
    
    public void displayContactNumber() {
        System.out.println("Contact number: " + contactNumber);
    }
}
