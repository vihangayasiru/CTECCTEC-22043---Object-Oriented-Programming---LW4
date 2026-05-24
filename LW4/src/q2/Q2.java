package q2;

import java.util.Scanner;

public class Q2 {
    static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double f = input.nextDouble();

        Temperature t2 = new Temperature();

        t2.setFahrenheit(f);

        System.out.println("Temperature in Celsius: " + t2.toCelsius());

    }
}
