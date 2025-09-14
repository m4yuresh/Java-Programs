package MyFirstPackage;

import java.util.Scanner;
public  class profitandloss{
  public static void main(String args[]){
     int cp,sp,profit,loss;
     Scanner scan=new Scanner(System.in);
     System.out.println("Enter Cost Price : " );
     cp=scan.nextInt();
     System.out.println("Enter Selling Price : ");
     sp=scan.nextInt();
        if (sp>cp){
            profit=sp-cp;
            System.out.println("Profit is "+ profit);}
        else    {loss=cp-sp;
                    System.out.println("Loss is " + loss);}
      scan.close();  
    }
}




