package com.homework.lesson_5.Task_1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static com.homework.lesson_5.Task_1.StudentManagement.*;

public class Task_Runner_1 {
    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();
        students.add(new Student("Иван", " 1", 1, Arrays.asList(4.0, 3.0, 4.0)));
        students.add(new Student("Пётр", " 2", 1, Arrays.asList(2.0, 2.0, 3.0)));
        students.add(new Student("Константин", " 3", 1, Arrays.asList(3.0, 4.0, 5.0)));
        students.add(new Student("Александр", " 4", 1, Arrays.asList(5.0, 4.0, 4.0)));

        removeStudentsBelowAverage(students);
        System.out.println("После удаления студентов со средним баллом < 3, остались:");
        for (Student s : students) {
            System.out.println(s.getName());
        }

        promoteStudents(students);
        System.out.println("\nПосле повышения курса:");
        for (Student s : students) {
            System.out.println(s);
        }

        System.out.println("\nСтуденты, которые перешли на 2-й курс:");
        printStudents(students, 2);
    }
}
