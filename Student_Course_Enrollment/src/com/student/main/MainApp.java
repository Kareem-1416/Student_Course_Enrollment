package com.student.main;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.HashSet;
import java.util.LinkedHashSet;

import com.student.model.Student;
import com.student.service.*;

public class MainApp {

    public static void main(String[] args) {

        // ArrayList
        ArrayListService arrayService = new ArrayListService();
        ArrayList<Student> list = arrayService.createStudentList();
        arrayService.display(list);

        // Duplicate Check
        DuplicateService duplicateService = new DuplicateService();
        duplicateService.addStudent(list, new Student(1, "Duplicate", "Java"));

        // HashSet
        HashSetService hashSetService = new HashSetService();
        HashSet<Student> hashSet = hashSetService.createSet(list);
        hashSetService.display(hashSet);

        // LinkedHashSet
        LinkedHashSetService linkedHashSetService = new LinkedHashSetService();
        LinkedHashSet<Student> linkedHashSet = linkedHashSetService.createSet(list);
        linkedHashSetService.display(linkedHashSet);

        // Iterator
        IteratorService iteratorService = new IteratorService();
        iteratorService.traverse(hashSet);
    }
}