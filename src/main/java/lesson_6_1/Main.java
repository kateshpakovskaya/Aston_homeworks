package lesson_6_1;

import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        students.add(new Student("Женя", "QA-1", 1, List.of(5, 5, 5, 4)));
        students.add(new Student("Ира", "QA-1", 1, List.of(3, 3, 3, 2)));
        students.add(new Student("Вова", "QA-2", 2, List.of(4, 4, 4, 3)));
        students.add(new Student("Даниил", "QA-2", 2, List.of(4, 4, 3, 4)));

        StudentService studentService = new StudentService();

        studentService.removeStudentsWithLowAverage(students);
        studentService.moveStudentsToNextCourse(students);

        System.out.println("Студенты 2 курса:");
        studentService.printStudents(students, 2);

        System.out.println("\nСтуденты 3 курса:");
        studentService.printStudents(students, 3);
    }
}
