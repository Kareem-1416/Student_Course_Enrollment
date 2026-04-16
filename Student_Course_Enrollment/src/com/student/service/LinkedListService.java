package com.student.service;

import java.util.ArrayList;
import java.util.LinkedList;
import com.student.model.Student;

public class LinkedListService {

    public LinkedList<Student> convert(ArrayList<Student> list) {

        LinkedList<Student> linkedList = new LinkedList<>(list);

        // Add at beginning
        linkedList.addFirst(new Student(100, "NewStudent", "AI"));

        // Remove last element
        linkedList.removeLast();

        return linkedList;
    }

    public void display(LinkedList<Student> list) {
        System.out.println("\n--- LinkedList ---");
        for (Student s : list) {
            System.out.println(s);
        }
    }
}