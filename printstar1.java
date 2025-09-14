package MyFirstPackage;

import java.util.Scanner;
public  class printstar1{
  public static void main(String args[]){
        int rows,spc;
        rows=5;
        spc= rows -1;
        for (int i=1;i<=rows;i++){
        for (int k=spc;k>=0;k--)
        System.out.print(" ");
        for (int j=1;j<=i;j++)
            System.out.print("* ");
     
         System.out.println("");
        spc--;

        }
  }
}




