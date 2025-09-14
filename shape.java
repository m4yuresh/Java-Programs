package MyFirstPackage;


import java.util.Scanner;

public class shape {

    private int width;
    private int height;

    shape() {
        // This Is No Arguments Constructor :-
        width = 10;
        height = 20;
        System.out.println("Im in a No arguments constructor");
        System.out.println("Width Is : " + width);
        System.out.println("Height Is : " + height);
    }

    shape(int w, int h) {
        // This Is No Parameterized Constructor :-
        width = w;
        height = h;
        System.out.println("Im in a Parameterized constructor");
        System.out.println("Width Is :" + width);
        System.out.println("Height Is : " + height);
    }

    public static void main(String[] args) {
        int wid, hei;
        Scanner input = new Scanner(System.in);
        wid = input.nextInt();
        hei = input.nextInt();

    }
}
