package com.student.service;

import java.util.ArrayList;
import com.student.model.Student;

public class DuplicateService {

    public void addStudent(ArrayList<Student> list, Student newStudent) {

        for (Student s : list) {
            if (s.getId() == newStudent.getId()) {
                System.out.println("Duplicate not added!");
                return;
            }
        }

        list.add(newStudent);
        System.out.println("Student added successfully!");
    }
}