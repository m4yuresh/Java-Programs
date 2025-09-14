package MyFirstPackage;

import java.util.Scanner;
public  class divide2numbers
{
    public static void main(String args[])
    {
       float x,y;
       System.out.println("Enter Two Numbers to Divide");
       Scanner scan = new Scanner(System.in);
       x=scan.nextInt();
       y=scan.nextInt();
       System.out.println("Result :"+ x/y);
       scan.close();
    }
}

