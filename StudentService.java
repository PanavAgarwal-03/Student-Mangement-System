import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class StudentService {

    private Scanner sc= new Scanner(System.in);

    //List to store all student records
    private List<Student> studentRecords = new ArrayList<>();


    //Add new student to student records
    public void addStudent(){
        System.out.print("Enter student Id: ");
        int id = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Enter student name: ");
        String name= sc.nextLine();
        System.out.print("Enter student email: ");
        String email = sc.nextLine();

        Student student = new Student(id, name, email);

        studentRecords.add(student);
        System.out.println("Student added.");
    }


    //View all students in current student records
    public void viewAllStudents(){
        if(studentRecords.isEmpty()) {
            System.out.println("No students.");
            return;
        }

        System.out.println("---------Students---------");
        for(Student student : studentRecords){
            System.out.println("Student Id: "+ student.getId());
            System.out.println("Student name: "+ student.getName());
            System.out.println("Student email: "+ student.getEmail());
            System.out.println("----------------------------");
        }
    }

    //View student using a particular ID
    public void viewStudentUsingId(){
        System.out.print("Enter student id to view student: ");
        int id = sc.nextInt();
        
        for (Student student : studentRecords) {
            if (student.getId() == id) {
                System.out.println("Student Id: " + student.getId());
                System.out.println("Student Name: " + student.getName());
                System.out.println("Student Email: " + student.getEmail());
                return;
            }
        }

        System.out.println("Student not found.");
    }

    //Update a student using ID, if any field left empty it will not be updated
    public void updateStudent(){
        System.out.print("Enter student id to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student student : studentRecords) {
            if (student.getId() == id) {
                System.out.print("Enter new name: ");
                String name=  sc.nextLine();
                if(name != null && !name.trim().isEmpty())student.setName(name);

                System.out.print("Enter new email: ");
                String email = sc.nextLine();

                if(email!=null && !email.trim().isEmpty())student.setEmail(email);

                System.out.println("Student updated successfully.");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    //Delete student using ID
    public void deleteStudent(){
        System.out.print("Enter student id to delete student: ");
        int id = sc.nextInt();
        Iterator<Student> iterator = studentRecords.iterator();

        while (iterator.hasNext()) {
            if(iterator.next().getId()==id){
                System.out.println("Student deleted.");
                iterator.remove();
                return;
            }
        }
        System.out.println("Student not found.");
    }

}
