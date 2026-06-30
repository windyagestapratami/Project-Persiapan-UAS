package controller;

import dao.CourseDAO;
import java.util.ArrayList;
import java.util.List;
import model.Course;

public class CourseController {
    private CourseDAO courseDAO = new CourseDAO();
    
    public CourseController() {
    }
    public int create(Course course) {
        // Logic Validasi
        if (course == null) {
            return 0;
        }

        if (course.getCode() == null || course.getCode().trim().isEmpty()) {
            return 0;
        }

        if (course.getCourseName() == null || course.getCourseName().trim().isEmpty()) {
            return 0;
        }

        if (course.getSKS() <= 0) {
            return 0;
        }

        if (course.getSemester() <= 0) {
            return 0;
        }

        return courseDAO.create(course);
    }

    public List<Course> getAll() {
        // Logic
        List<Course> courses = courseDAO.getAll();

        if (courses == null) {
            return new ArrayList<>();
        }

        return courses;
    }
    
    public int countCourse() {
    int total = courseDAO.countCourse();

    if (total < 0) {
        return 0;
    }

    return total;
}
    
    public List<Course> getCourse(int page, int limit) {

    if (page <= 0) {
        page = 1;
    }

    if (limit <= 0) {
        limit = 10;
    }

    List<Course> courses = courseDAO.getCourse(page, limit);

    if (courses == null) {
        return new ArrayList<>();
    }

    return courses;
}
    
    public Course search(String code) {
    if (code == null || code.trim().isEmpty()) {
        return null;
    }

    return courseDAO.search(code);
}

    public int update(Course course, String code) {
        // Logic Validasi
        if (course == null) {
            return 0;
        }

        if (code == null || code.trim().isEmpty()) {
            return 0;
        }

        if (course.getCourseName() == null || course.getCourseName().trim().isEmpty()) {
            return 0;
        }

        if (course.getSKS() <= 0) {
            return 0;
        }

        if (course.getSemester() <= 0) {
            return 0;
        }

        return courseDAO.update(course, code);
    }

    public int delete(String code) {
        // Logic Validasi
        if (code == null || code.trim().isEmpty()) {
            return 0;
        }

        return courseDAO.delete(code);
    }
}