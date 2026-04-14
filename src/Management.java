import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Management {
    List<Student> students = new ArrayList<>();
    public void addStudent(String na, int id, Double mrks){
        students.add(new Student(na, id, mrks));
    }
    public void viewAllStudent(){
        System.out.println("The number of student: " + students.size());
        for(Student s : students){
            s.display();
            System.out.println();
        }
    }
    public void searchStudentbyId(int id){
        boolean found = false;
        for(Student s : students){
            if(s.getId() == id){
                found = true;
                System.out.println("Name: " + s.getName());
                System.out.println("Marks: " + s.getMarks());
                break;
            }
        }
        if(!found){
            System.out.println("Student by id " + id + " not found.");
        }
    }
    public void deleteStudentbyId(){
// done using removeIf ig too lazy rn
    }
}
