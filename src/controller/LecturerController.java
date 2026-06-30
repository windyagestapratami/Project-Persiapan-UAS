/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author U S E R
 */
import dao.LecturerDAO;
import java.util.ArrayList;
import java.util.List;
import model.Lecturer;

public class LecturerController {

    private LecturerDAO lectureDAO = new LecturerDAO();

    public LecturerController() {
    }

    public int create(Lecturer lecturer) {
        // Logic
        if (lecturer == null) {
            return 0;
        }

        if (lecturer.getIdCard() == null || lecturer.getIdCard().trim().isEmpty()) {
            return 0;
        }

        if (lecturer.getName() == null || lecturer.getName().trim().isEmpty()) {
            return 0;
        }

        if (lecturer.getNidn() == null || lecturer.getNidn().trim().isEmpty()) {
            return 0;
        }

        if (lecturer.getExpertise() == null || lecturer.getExpertise().trim().isEmpty()) {
            return 0;
        }

        return lectureDAO.create(lecturer);
    }

    public List<Lecturer> getAll() {
        // Logic
        List<Lecturer> lecturers = lectureDAO.getAll();

        if (lecturers == null) {
            return new ArrayList<>();
        }

        return lecturers;
    }

    public int countLecturer() {
    int total = lectureDAO.countLecturer();

    if (total < 0) {
        return 0;
    }

    return total;
}

    public List<Lecturer> getLecturer(int page, int limit) {
    if (page <= 0) {
        page = 1;
    }

    if (limit <= 0) {
        limit = 10;
    }

    List<Lecturer> lecturers = lectureDAO.getLecturer(page, limit);

    if (lecturers == null) {
        return new ArrayList<>();
    }

    return lecturers;
}
    
    public Lecturer search(String nidn) {
    // Logic
    if (nidn == null || nidn.trim().isEmpty()) {
        return null;
    }

    return lectureDAO.search(nidn);
}

    public int update(Lecturer lecturer, String idCard) {

        // Logic
        if (lecturer == null) {
            return 0;
        }

        if (idCard == null || idCard.trim().isEmpty()) {
            return 0;
        }

        if (lecturer.getName() == null || lecturer.getName().trim().isEmpty()) {
            return 0;
        }

        if (lecturer.getNidn() == null || lecturer.getNidn().trim().isEmpty()) {
            return 0;
        }

        if (lecturer.getExpertise() == null || lecturer.getExpertise().trim().isEmpty()) {
            return 0;
        }

        return lectureDAO.update(lecturer, idCard);
    }

    public int delete(String idCard) {
        // Logic
        if (idCard == null || idCard.trim().isEmpty()) {
            return 0;
        }

        return lectureDAO.delete(idCard);
    }
}