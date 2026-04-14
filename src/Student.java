public class Student {
    private String name;
    private int Id;
    private double marks;
    Student(String n, int id, double mrk){
        name = n;
        Id = id;
        marks = mrk;
    }
    int getId(){return this.Id;
    }
    String getName(){return this.name;
    }
    Double getMarks(){return this.marks;
    }
    void display(){
        System.out.println("Name: " + this.getName());
        System.out.println("id: " + this.getId());
        System.out.println("Marks: " + this.getMarks());
    }
}
