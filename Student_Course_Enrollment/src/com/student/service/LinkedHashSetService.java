package com.student.service;

import java.util.LinkedHashSet;
import java.util.ArrayList;
import com.student.model.Student;

public class LinkedHashSetService {

    public LinkedHashSet<Student> createSet(ArrayList<Student> list) {

        LinkedHashSet<Student> set = new LinkedHashSet<>(list);

        return set;
    }

    public void display(LinkedHashSet<Student> set) {
        System.out.println("\n--- LinkedHashSet ---");
        for (Student s : set) {
            System.out.println(s);
        }
    }
}