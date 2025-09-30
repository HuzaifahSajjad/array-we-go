// ArrayCreationLab.java
// 9/30/2025
// Huzaifah Sajjad
import java.util.Scanner;
public class ArrayCreationLab {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] scores;
        scores = new int[5];
        System.out.println("Array length: " + scores.length);
        String[] colors = {"Red", "Green", "Blue"};
        for (String color : colors) {
            System.out.println(color);
        }
        double[] prices = new double[3];
        prices[0] = 9.99;
        prices[1] = 14.50;
        prices[2] = 20.00;
        for (double price : prices) {
            System.out.print(price + " ");
        }
        System.out.print("\nHow many favorite foods? ");
        int foodNum = scanner.nextInt();
        String[] foods = new String[foodNum];
        for (int i = 0; i < foodNum; i++) {
            System.out.print("Enter food " + (i+1) + ": ");
            foods[i] = scanner.next();
        }
        System.out.print("Your favorite foods are: ");
        for (int i = 0; i < foodNum; i++) {
            System.out.print(foods[i]);
            if (foodNum-1 != i) {
                System.out.print(", ");
            }
        }
        scanner.close();
    }
}