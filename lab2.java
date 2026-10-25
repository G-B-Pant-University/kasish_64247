
import java.util.Scanner;

class Student {
    String name;
    String course;
    char gender;

    public Student(String name, String course, char gender) {
        this.name = name;
        this.course = course;
        this.gender = gender;
    }

    static void StudentDetails(Student[] students) {
        boolean[] allocated = new boolean[21];
        int room = 1;

        for (int i = 0; i < 21; i++) {
            if (allocated[i]) {
                continue;
            }

            for (int j = i + 1; j < 21; j++) {
                if (!allocated[j] && students[i].gender == students[j].gender) {
                    if (room <= 10) {
                        System.out.println(
                            "Room " + room + ": "
                            + students[i].name + " (" + students[i].course + ") and "
                            + students[j].name + " (" + students[j].course + ")"
                        );

                        allocated[i] = true;
                        allocated[j] = true;
                        room++;
                    }
                    break;
                }
            }
        }

        System.out.println("\nStudents without room:");

        for (int i = 0; i < 21; i++) {
            if (!allocated[i]) {
                System.out.println(
                    students[i].name + " - "
                    + students[i].course + " - "
                    + students[i].gender
                );
            }
        }
    }
}

public class lab2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[21];

        for (int i = 0; i < 21; i++) {
            System.out.println("\nEnter details of Student " + (i + 1));

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter course: ");
            String course = sc.nextLine();

            System.out.print("Enter gender (M/F): ");
            char gender = sc.nextLine().charAt(0);

            students[i] = new Student(name, course, gender);
        }

        Student.StudentDetails(students);
        sc.close();
    }
}
