import java.util.Scanner;

public class Students{
    private String name;
    private int rollno;
    private int marks;

    public void input(){
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter your name: ");
        name = sc.nextLine();

        System.out.print("Enter your roll number: ");
        rollno = sc.nextInt();

        System.out.print("Enter your marks: ");
        marks = sc.nextInt();

        sc.close();

    }
    public void display(){
        System.out.println("---Student Details---");

        System.out.println("Name : " + name );
        System.out.println("Roll number : " + rollno);
        System.out.println("Marks : " + marks );

    }
    public static void main(String[] args){
       Students stu = new Students();
       stu.input();
       stu.display();

    }
}
