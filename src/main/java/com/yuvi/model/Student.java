package com.yuvi.model;

public class Student {
    private String roll;
    private String name;
    private String studentClass;
    private String username;
    private String password;

    // Default constructor
    public Student() {}

    // Constructor for student details (without login)
    public Student(String roll, String name, String studentClass) {
        this.roll = roll;
        this.name = name;
        this.studentClass = studentClass;
    }

    // Constructor for all details including login
    public Student(String roll, String name, String studentClass, String username, String password) {
        this.roll = roll;
        this.name = name;
        this.studentClass = studentClass;
        this.username = username;
        this.password = password;
    }

    // Getters & Setters
    public String getRoll() { return roll; }
    public void setRoll(String roll) { this.roll = roll; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getStudentClass() { return studentClass; }
    public void setStudentClass(String studentClass) { this.studentClass = studentClass; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    // Added for EL compatibility
    public String getRollNo() {
        return roll;
    }

    public void setRollNo(String rollNo) {
        this.roll = rollNo;
    }
}
