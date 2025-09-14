package MyFirstPackage;

import java.util.Scanner;
public  class fouroperation
{
    public static void main(String args[])
    {
       int x,y;
       System.out.println("Enter Any Two Numbers");
       Scanner scan = new Scanner(System.in);
       x=scan.nextInt();
       y=scan.nextInt();
       System.out.println("Result of Division :"+ (x/y));
       System.out.println("Result of Addition :"+ (x+y));
       System.out.println("Result of Substraction :"+ (x-y));
       System.out.println("Result of Multiplication :"+ (x*y));
       scan.close();
    }
}


