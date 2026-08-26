import java.util.ArrayList;

public class StudentArrayList {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<Student>();

        students.add(new Student(999, "James", "Denver"));
        students.add(new Student(111, "Sophia", "Pueblo"));
        students.add(new Student(777, "Ethan", "Aurora"));
        students.add(new Student(333, "Isabella", "Colorado Springs"));
        students.add(new Student(888, "Mason", "Fountain"));
        students.add(new Student(222, "Emma", "Monument"));
        students.add(new Student(666, "Lucas", "Peyton"));
        students.add(new Student(444, "Mia", "Falcon"));
        students.add(new Student(555, "Noah", "Manitou Springs"));
        students.add(new Student(100, "Ava", "Woodland Park"));

        SelectionSort.sort(students, new NameComparator());

        System.out.println("\nStudents Sorted by Name:");
        printStudents(students);

        SelectionSort.sort(students, new RollNoComparator());

        System.out.println("\nStudents Sorted by Roll Number:");
        printStudents(students);
    }

    public static void printStudents(ArrayList<Student> students) {
        for (Student student : students) {
            System.out.println(student);
        }
    }
}