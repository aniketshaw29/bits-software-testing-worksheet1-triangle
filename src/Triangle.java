import java.util.Scanner;

public class Triangle {

    public static String classifyTriangle(int a, int b, int c) {
        // invalid: non-positive sides
        if (a <= 0 || b <= 0 || c <= 0) {
            return "Invalid Triangle";
        }
        // invalid: triangle inequality
        if (a + b <= c || a + c <= b || b + c <= a) {
            return "Invalid Triangle";
        }
        // equilateral
        if (a == b && b == c) {
            return "Equilateral Triangle";
        }
        // isosceles
        if (a == b || b == c || a == c) {
            return "Isosceles Triangle";
        }
        // scalene
        return "Scalene Triangle";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side 1: ");
        int a = sc.nextInt();

        System.out.print("Enter side 2: ");
        int b = sc.nextInt();

        System.out.print("Enter side 3: ");
        int c = sc.nextInt();

        System.out.println(classifyTriangle(a, b, c));

        sc.close();
    }
}
