/*public class RectangleArea {
    public static void main(String[] args) {
        int length = 10;
        int width = 5;

        int area = length * width;

        System.out.println("Area of the rectangle is: " + area);
    }
}
*/



import java.util.Scanner;

public class RectangleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        int length = sc.nextInt();

        System.out.print("Enter width: ");
        int width = sc.nextInt();

        int area = length * width;

        System.out.println("Area of the rectangle is: " + area);
    }
}
