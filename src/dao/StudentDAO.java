/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author U S E R
 */
// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package dao;

import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Student;

public class StudentDAO {
   private Connection connection;

   public StudentDAO() {
      try {
         this.connection = DBConnection.getConnection();
      } catch (SQLException ex) {
         Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, (String)null, ex);
      }

   }

   public int create(Student student) {
      try {
         String sql = "INSERT INTO students (idCard, nim, name, StudiProgram) VALUES(?,?,?,?)";
         PreparedStatement stmt = this.connection.prepareStatement(sql);
         stmt.setString(1, student.getIdCard());
         stmt.setString(2, student.getNim());
         stmt.setString(3, student.getName());
         stmt.setString(4, student.getStudiProgram());
         int respon = stmt.executeUpdate();
         return respon;
         
      } catch (SQLException var4) {
         return 0;
      }
   }

   public List<Student> getStudent() {
      List<Student> students = new ArrayList();
      try {
         String sql = "SELECT * FROM students";
         PreparedStatement stmt = this.connection.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery();

         while(rs.next()) {
            int id = rs.getInt("studentID");
            String idCard = rs.getString("idCard");
            String nim = rs.getString("nim");
            String name = rs.getString("name");
            String StudiProgram = rs.getString("StudiProgram");
            students.add(new Student(idCard, name, nim, StudiProgram ));
         }
      } catch (SQLException e) {
         e.printStackTrace();
      }

      return students;
   }

   public int update(Student student, String nim) {
      try {
         String sql = "UPDATE students SET idCard=?,  name=?, StudiProgram=? WHERE NIM=?";
         PreparedStatement stmt = this.connection.prepareStatement(sql);
         stmt.setString(1, student.getIdCard());
         stmt.setString(2, student.getName());
         stmt.setString(3, student.getStudiProgram());
         stmt.setString(4, nim);
         int respon = stmt.executeUpdate();
         return respon;
      } catch (SQLException var5) {
         return 0;
      }
   }

   public int delete(String nim) {
      try {
         String sql = "DELETE FROM students  WHERE NIM=?";
         PreparedStatement stmt = this.connection.prepareStatement(sql);
         stmt.setString(1, nim);
         int respon = stmt.executeUpdate();
         return respon;
      } catch (SQLException var4) {
         return 0;
      }
   }

   public Student search(String nim) {
      Student student = null;
      try {
         String sql = "SELECT * FROM students WHERE nim=?";
         PreparedStatement stmt = this.connection.prepareStatement(sql);
         stmt.setString(1, nim);
         ResultSet rs = stmt.executeQuery();
         if (rs.next()) {
            String idCard = rs.getString("idCard");
            String name = rs.getString("name");
            String StudiProgram = rs.getString("StudiProgram");
            student = new Student(idCard, name, nim, StudiProgram);
         }
      } catch (SQLException e) {
         e.printStackTrace();
      }

      return student;
   }
   public int countStudent() {
      int total = 0;
      try {
         String sql = "SELECT COUNT(*) AS total FROM students";
         PreparedStatement stmt = this.connection.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery();
         if (rs.next()) {
            total = rs.getInt("total");
         }
      } catch (SQLException e) {
         e.printStackTrace();
      }

      return total;
   }

   public List<Student> getStudent(int page, int limit) {
      List<Student> students = new ArrayList();
      try {
         int offset = (page - 1) * limit;
         String sql = "SELECT * FROM students LIMIT ? OFFSET ?";
         PreparedStatement stmt = this.connection.prepareStatement(sql);
         stmt.setInt(1, limit);
         stmt.setInt(2, offset);
         ResultSet rs = stmt.executeQuery();

         while(rs.next()) {
            String idCard = rs.getString("idCard");
            String nim = rs.getString("nim");
            String name = rs.getString("name");
            String StudiProgram = rs.getString("StudiProgram");
            students.add(new Student(idCard, name, nim, StudiProgram));
         }
      } catch (SQLException e) {
         e.printStackTrace();
      }

      return students;
   }
}
