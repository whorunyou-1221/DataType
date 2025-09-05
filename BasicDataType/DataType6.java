/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BasicDataType;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class DataType6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the starting number of the range: ");
        int start = sc.nextInt();

        System.out.print("Enter the ending number of the range: ");
        int end = sc.nextInt();

        if (start > end) {
            System.out.println("Invalid range! Starting number should be less than or equal to the ending number.");
        } else {
            System.out.println("\nMultiplication Table from " + start + " to " + end + ":\n");

            for (int i = start; i <= end; i++) {
                System.out.println("Multiplication Table for " + i + ":");
                for (int j = 1; j <= 10; j++) {
                    System.out.println(i + " x " + j + " = " + (i * j));
                }
                System.out.println(); 
            }
        }

        sc.close();
    }
}

