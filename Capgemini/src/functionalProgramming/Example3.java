package functionalProgramming;
import java.util.*;

public class Example3 {

    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(2, "xyz", 44));
        list.add(new Student(1, "abc", 19));
        list.add(new Student(3, "pqr", 23));

        // Sorting using Lambda (by marks)
        Collections.sort(list, (s1, s2) -> s1.getMarks() - s2.getMarks());

        list.forEach(System.out::println);
    }
}

class Student {

    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    int getMarks() {
        return marks;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + marks;
    }
}
