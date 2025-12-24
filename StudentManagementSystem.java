import java.util.Scanner;

public class StudentManagementSystem{

    
    public static void main(String[] args) {
        
        StudentService studentService = new StudentService();
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("---------------------------------");
            System.out.println("Welcome to student record section");
            System.out.println("1. Add a new student");
            System.out.println("2. View all students");
            System.out.println("3. View a student using ID");
            System.out.println("4. Update a student using ID");
            System.out.println("5. Delete a student using ID");
            System.out.println("6. Exit");
            System.out.println("-------------------------");
            System.out.print("Enter a choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> studentService.addStudent();

                case 2 -> studentService.viewAllStudents();

                case 3 -> studentService.viewStudentUsingId();

                case 4 -> studentService.updateStudent();

                case 5 -> studentService.deleteStudent();

                case 6 -> {
                    sc.close();
                    System.exit(0);
                }

                default -> System.out.println("Invalid choice");
            }
            
        }
        
    }

    
}