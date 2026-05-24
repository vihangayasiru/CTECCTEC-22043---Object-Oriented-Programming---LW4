package q3;

import java.util.Scanner;

public class Q3 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter inner radius: ");
        double ri = input.nextDouble();

        System.out.print("Enter outer radius: ");
        double ro = input.nextDouble();

        Circle outer = new Circle(ro);
        Circle inner = new Circle(ri);

        double Shaded_Area = outer.computeArea() - inner.computeArea();

        System.out.println("Shaded Area: " + Shaded_Area);

        System.out.println("Outer Circumference: " + outer.computeCircumference());

        System.out.println("Inner Circumference: " + inner.computeCircumference());

    }
}
