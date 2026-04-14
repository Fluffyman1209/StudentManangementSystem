import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Student Management System.");
        boolean programRun = true;
        int input;
        int id;
        double marks;
        String name;
        Management school = new Management();
        while(programRun){
            System.out.println("1. Add Student");
            System.out.println("2. view students");
            System.out.println("3. Search by Id");
            System.out.println("4. Delete by ID");
            System.out.println("5. quit");
            System.out.println("Enter: ");
            input = scanner.nextInt();
            scanner.nextLine();
            switch (input){
                case 1:
                    System.out.println("Enter name: ");
                    name = scanner.nextLine();
                    System.out.println("Enter id: ");
                    id = scanner.nextInt();
                    System.out.println("Enter marks: ");
                    marks = scanner.nextDouble();
                    school.addStudent(name, id, marks);
                    break;
                case 2:
                    school.viewAllStudent();
                    break;
                case 3:
                    System.out.println("Enter id: ");
                    id = scanner.nextInt();
                    school.searchStudentbyId(id);
                    break;
                case 4:
                    System.out.println("not available");
                    break;
                case 5:
                    programRun = false;
                    break;
                default:
                    System.out.println("no");
            }
        }

    }
}
