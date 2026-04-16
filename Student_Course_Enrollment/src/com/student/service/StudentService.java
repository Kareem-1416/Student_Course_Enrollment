package com.student.service;

import com.student.dao.StudentDAO;
import com.student.model.Student;

import java.util.List;

public class StudentService {

    StudentDAO dao = new StudentDAO();

    public void addStudent(String name, String course) {
        dao.addStudent(new Student(name, course));
    }

    public void displayStudents() {

        List<Student> list = dao.getAllStudents();

        for (Student s : list) {
            System.out.println(
                "ID: " + s.getId() +
                ", Name: " + s.getName() +
                ", Course: " + s.getCourse()
            );
        }
    }

    public void deleteStudent(int id) {
        dao.deleteStudent(id);
    }

    public void updateStudent(int id, String name, String course) {
        dao.updateStudent(id, name, course);
    }
}