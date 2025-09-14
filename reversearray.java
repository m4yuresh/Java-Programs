package MyFirstPackage;


import java.util.Scanner;

public class reversearray {

    public static void main(String args[]) {
        int[] arr1 = {5, 15, 20, 25};
        System.out.println("Origional Array is :");
        for (int i = 0; i < arr1.length; i++) {
            System.out.println(arr1[i]);
        }
        System.out.println("Reverse Array is :");
        for (int i = arr1.length - 1; i >= 0; i--) {
            System.out.println(arr1[i]);

        }

    }
}
