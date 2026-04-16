package com.student.service;

import java.util.HashSet;
import java.util.ArrayList;
import com.student.model.Student;

public class HashSetService {

    public HashSet<Student> createSet(ArrayList<Student> list) {

        HashSet<Student> set = new HashSet<>(list);

        return set;
    }

    public void display(HashSet<Student> set) {
        System.out.println("\n--- HashSet ---");
        for (Student s : set) {
            System.out.println(s);
        }
    }
}