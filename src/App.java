import java.util.HashMap;
import java.util.Scanner;

public class App {
    static HashMap<Integer, Student> studentMap = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) 
        {
            System.out.println("\n--- University Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Display Students");
            System.out.println("4. Sort by Marks");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

                switch (choice) 
                {

                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        double marks = sc.nextDouble();

                        StudentDAO.addStudentDB(id, name, marks);
                        break;

                    case 2:
                        System.out.print("Enter ID to remove: ");
                        int removeId = sc.nextInt();

                        StudentDAO.deleteStudentDB(removeId);
                        break;

                    case 3:
                        StudentDAO.displayStudentsDB();
                        break;

                    case 4:
                        StudentDAO.sortStudentsByMarksDesc();
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
                sc.close();
            
        }
    }
}
