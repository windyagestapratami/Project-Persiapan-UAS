/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author U S E R
 */
// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package controller;
import dao.StudentDAO;
import java.util.ArrayList;
import java.util.List;
import model.Student;

public class StudentController {

    private StudentDAO studentDAO = new StudentDAO();

    public StudentController() {
    }

    public int create(Student student) {
        // Logic
        if (student == null) {
            return 0;
        }

        if (student.getIdCard() == null || student.getIdCard().trim().isEmpty()) {
            return 0;
        }

        if (student.getName() == null || student.getName().trim().isEmpty()) {
            return 0;
        }

        if (student.getNim() == null || student.getNim().trim().isEmpty()) {
            return 0;
        }

        if (student.getStudiProgram() == null || student.getStudiProgram().trim().isEmpty()) {
            return 0;
        }

        return studentDAO.create(student);
    }

    public List<Student> getStudent() {
        // Logic
        List<Student> students = studentDAO.getStudent();

        if (students == null) {
            return new ArrayList<>();
        }

        return students;
    }

    public int countStudent() {
        // Logic
        int total = studentDAO.countStudent();

        if (total < 0) {
            return 0;
        }

        return total;
    }

    public int update(Student student, String nim) {
        // Logic
        if (student == null) {
            return 0;
        }

        if (nim == null || nim.trim().isEmpty()) {
            return 0;
        }

        if (student.getName() == null || student.getName().trim().isEmpty()) {
            return 0;
        }

        if (student.getIdCard() == null || student.getIdCard().trim().isEmpty()) {
            return 0;
        }

        if (student.getStudiProgram() == null || student.getStudiProgram().trim().isEmpty()) {
            return 0;
        }

        return studentDAO.update(student, nim);
    }

    public int delete(String nim) {
        // Logic
        if (nim == null || nim.trim().isEmpty()) {
            return 0;
        }

        return studentDAO.delete(nim);
    }

    public Student search(String nim) {
        // Logic
        if (nim == null || nim.trim().isEmpty()) {
            return null;
        }

        return studentDAO.search(nim);
    }

    public List<Student> getStudent(int page, int limit) {
        // Logic
        if (page <= 0) {
            page = 1;
        }

        if (limit <= 0) {
            limit = 10;
        }

        List<Student> students = studentDAO.getStudent(page, limit);

        if (students == null) {
            return new ArrayList<>();
        }

        return students;
    }
}