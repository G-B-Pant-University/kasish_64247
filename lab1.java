import java.util.Scanner;

public class lab1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] name = new String[21];
        String[] course = new String[21];
        char[] gender = new char[21];

        for (int i = 0; i < 21; i++) {

            System.out.println("\nEnter details of Student " + (i + 1));

            System.out.print("Enter name: ");
            name[i] = sc.nextLine();

            System.out.print("Enter course: ");
            course[i] = sc.nextLine();

            System.out.print("Enter gender (M/F): ");
            gender[i] = sc.nextLine().charAt(0);
        }

        StudentDetails(name, course, gender);

        sc.close();
    }

    static void StudentDetails(String[] name, String[] course, char[] gender) {

        boolean[] allocated = new boolean[21];

        int room = 1;

        for (int i = 0; i < 21; i++) {

            if (allocated[i]) {
                continue;
            }
            else{
                System.out.println(
                    name[i] + " and gender: " + gender[i]
                );
            }

            for (int j = i + 1; j < 21; j++) {

                if (!allocated[j] && gender[i] == gender[j]) {

                    if (room <= 10) {

                        System.out.println(
                            "Room " + room + ": "
                            + name[i] + " and " + name[j]
                        );

                        allocated[i] = true;
                        allocated[j] = true;

                        room++;
                    }

                    break;
                }
            }
        }

        System.out.println("\nStudent without room:");
        }
    }