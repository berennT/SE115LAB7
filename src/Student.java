//scenario 1.2, 1.3, 1.4:
public class Student {
    private String name;
    private int age;
    public Student(){
        name="Anna";
        age=21;
    }
    public Student(String a,int b){
        name=a;
        age=b;
    }
    public void printStudentInfo(){
        System.out.println("Student's name: "+ name);
        System.out.println("Student's age: "+ age);
    }

}
