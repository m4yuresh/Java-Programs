package MyFirstPackage;

import java.util.InputMismatchException;
import java.util.Scanner;

//class InputMismatchException extends Exception {
//
//    InputMismatchException(String a) {
//        super(a);
//
//    }
//}
class trycatchWreferences {

    int a, b;

    void method1() throws ArithmeticException, InputMismatchException {
        try {
            Scanner sc = new Scanner(System.in);
            a = sc.nextInt();
            b = sc.nextInt();
            int c = a / b;
            System.out.println(c);

        } catch (ArithmeticException e) {
            System.out.println("Wrong Input : Cannot Divide by Zero");
        }
    }

    public static void main(String[] args) throws Exception {
        trycatchWreferences t = new trycatchWreferences();

        try {
            t.method1();
        } catch (InputMismatchException x) {
            System.out.println("Wrong Input : Please Enter Any Valid Number");
        }

    }
}
