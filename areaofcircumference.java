package MyFirstPackage;

import java.util.Scanner;
public  class areaofcircumference
{
    public static void main(String args[])
    {
       float r,area,circumference;
     System.out.println("Enter The Value Of Radius : " );
     Scanner scan=new Scanner(System.in);
     r=scan.nextFloat();
     System.out.println("Area Of Circle : "+(3.14*r*r));
     System.out.println("Area Of Circle : "+(2*3.14*r));
     scan.close();  
    }
}



