/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import model.Course;

/**
 *
 * @author U S E R
 */
public class KRS {

    private Course course;
    private int sks;
    private double score;
    private String grade;
    private Lecturer pengampu;
    private String semester;

    public KRS(Course course, Lecturer pengampu, String semester,  double score) {
        this.course = course;
        this.sks = course.getSKS();
        this.score = score;
        this.grade = setGrade();
        this.pengampu = pengampu;
        this.semester = semester;
    }

    public Course getCourse() {
        return course;
    }

    public int getSKS() {
        return sks;
    }

    public double getScore() {
        return score;
    }

    public String getGrade() {
        return grade;
    }

    public Lecturer getPengampu() {
        return pengampu;
    }

    public String getSemester() {
        return semester;
    }

    private String setGrade() {

        if (score >= 85)
            return "A";
        else if (score >= 75)
            return "B";
        else if (score >= 60)
            return "C";
        else
            return "D";
    }
}