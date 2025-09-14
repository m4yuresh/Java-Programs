package MyFirstPackage;

import java.util.Scanner;
public  class sizeconversion{
  public static void main(String args[]){
        String size;
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter The Size In Capital Letters :" );
        size=scan.nextLine();
            switch(size){
                case "M" :System.out.println("Size Is 38 Cms" );
                break;
                case "L" :System.out.println("Size Is 40 Cms" );
                break;
                case "XL":System.out.println("Size Is 42 Cms" );
                break;
                case "XXL":System.out.println("Size Is 44 Cms" );
                break;
                case "XXXL":System.out.println("Size Is 48 Cms" );
                break;
                default:System.out.println("Invalid Size Entered" );
        }
   }
}




