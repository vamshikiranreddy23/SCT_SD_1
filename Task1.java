package Intership;
import java.util.Scanner;
public class Task1 {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.println("Temperature Converter");
            System.out.println("----------------------");

            System.out.print("Enter temperature: ");
            double temp = sc.nextDouble();

            System.out.println("\nChoose input unit:");
            System.out.println("1. Celsius");
            System.out.println("2. Fahrenheit");
            System.out.println("3. Kelvin");
            int from = sc.nextInt();

            System.out.println("\nChoose output unit:");
            System.out.println("1. Celsius");
            System.out.println("2. Fahrenheit");
            System.out.println("3. Kelvin");
            int to = sc.nextInt();

            double result = temp;

            if (from == to) {
                result = temp;
            } else if (from == 1 && to == 2) {
                result = (temp * 9 / 5) + 32;
            } else if (from == 1 && to == 3) {
                result = temp + 273.15;
            } else if (from == 2 && to == 1) {
                result = (temp - 32) * 5 / 9;
            } else if (from == 2 && to == 3) {
                result = (temp - 32) * 5 / 9 + 273.15;
            } else if (from == 3 && to == 1) {
                result = temp - 273.15;
            } else if (from == 3 && to == 2) {
                result = (temp - 273.15) * 9 / 5 + 32;
            } else {
                System.out.println("Invalid choice!");
                return;
            }

            System.out.printf("\nConverted Temperature: %.2f%n", result);

            sc.close();
        }
    }

