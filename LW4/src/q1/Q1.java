package q1;

import java.util.Scanner;

public class Q1 {
    static void main(String[] args) {

        Scanner newScan = new Scanner(System.in);

        System.out.println("Enter temperature in Celsius: ");
        double celsius = newScan.nextDouble();

        Temperature t1 = new Temperature(celsius);

        System.out.println("Temperature in Fahrenheit: "+ t1.toFahrenheit());

    }
}
