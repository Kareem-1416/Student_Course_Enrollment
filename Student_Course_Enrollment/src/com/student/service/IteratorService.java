package com.student.service;

import java.util.HashSet;
import java.util.Iterator;
import com.student.model.Student;

public class IteratorService {

    public void traverse(HashSet<Student> set) {

        System.out.println("\n--- Iterator Traversal ---");

        Iterator<Student> it = set.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}