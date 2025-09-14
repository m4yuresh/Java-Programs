package MyFirstPackage;


import java.util.Scanner;

public class commonElementin2array {

    public static void main(String args[]) {
        int[] arr1 = {5, 15, 20, 25, 30, 35, 440, 45, 50, 333};
        int[] arr2 = {500, 30, 88, 78, 440, 89, 99, 50, 333};
        int com;
        com = arr1[0];
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] == arr2[j]) {
                    System.out.println("The Common in Array is :" + arr1[i]);
                }

            }

        }
    }
}
