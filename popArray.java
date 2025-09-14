package MyFirstPackage;


import java.util.Scanner;

public class popArray {

    public static void main(String args[]) {
        int[] arr = new int[5];
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Value in Array:");
        for (int i = 0; i < 5; i++) {
            System.out.println("Array element #" + (i + 1));
            arr[i] = in.nextInt();
        }
        for (int i = 0; i < 5; i++) {
            System.out.println("Array Value is :" + arr[i]);
        }
    }

}
