package MyFirstPackage;


import java.util.*;

public class freqofElementinarray {

    static int frequency(int arr[], int n, int x) {
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == x) {
                count++;
            }
        }
        return count;
    }

    public static void main(String args[]) {
        int freq;
        int arr[] = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        System.out.println("Enter An Element Between 0 to 9");
        Scanner scan = new Scanner(System.in);
        freq = scan.nextInt();
        
        int n = arr.length;
        System.out.println("frequency is " + arr.length);
        scan.close();
    }
}
