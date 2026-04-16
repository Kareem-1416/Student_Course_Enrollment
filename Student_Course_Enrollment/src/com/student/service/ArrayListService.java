package com.student.service;

import java.util.ArrayList;
import com.student.model.Student;

public class ArrayListService {

    public ArrayList<Student> createStudentList() {

        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(1, "Kareem", "Java"));
        list.add(new Student(2, "Sameer", "Python"));
        list.add(new Student(3, "Athiya", "C++"));
        list.add(new Student(4, "Rahul", "JavaScript"));
        list.add(new Student(5, "Ayesha", "SQL"));

        return list;
    }

    public void display(ArrayList<Student> list) {
        System.out.println("\n--- ArrayList ---");
        for (Student s : list) {
            System.out.println(s);
        }
    }
}