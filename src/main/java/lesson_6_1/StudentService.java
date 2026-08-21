package lesson_6_1;

import java.util.Iterator;
import java.util.List;

public class StudentService {
    public void removeStudentsWithLowAverage(List<Student> students) {
        Iterator<Student> iterator = students.iterator();

        while (iterator.hasNext()) {
            Student student = iterator.next();

            if (student.getAverageGrade() < 3) {
                System.out.println("Отчислен студент: " + student.getName());
                iterator.remove();
            }
        }
    }

    public void moveStudentsToNextCourse(List<Student> students) {
        for (Student student : students) {
            if (student.getAverageGrade() >= 3) {
                student.moveToNextCourse();
            }
        }
    }

    public void printStudents(List<Student> students, int course) {
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }
}
