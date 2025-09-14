package MyFirstPackage;


import java.util.Scanner;

public class highestElementinArray {

    public static void main(String args[]) {
        int[] arr = {5, 15, 20, 25, 30, 35, 440, 45, 50};
        int high;
        high = arr[0];
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > high) {
                high = arr[i];
            }

        }
        System.out.println("The Highest Value in Array is :" + high);
    }

}
