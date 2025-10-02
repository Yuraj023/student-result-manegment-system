/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.yuvi.model;

public class Result {
    private int id;
    private String studentRoll;
    private String subject;
    private int marks;
    private String term; // optional

    public Result() {}

    public Result(int id, String studentRoll, String subject, int marks) {
        this.id = id;
        this.studentRoll = studentRoll;
        this.subject = subject;
        this.marks = marks;
    }

    // getters / setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getStudentRoll() { return studentRoll; }
    public void setStudentRoll(String studentRoll) { this.studentRoll = studentRoll; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public int getMarks() { return marks; }
    public void setMarks(int marks) { this.marks = marks; }

    public String getTerm() { return term; }
    public void setTerm(String term) { this.term = term; }
}

