/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package penglyjava;

/**
 *
 * @author MSI
 */
import java.lang.ArrayIndexOutOfBoundsException;
import java.util.Scanner;
public class twoarray {
    public static void main(String[] arg){
        Scanner input=new Scanner(System.in);
              int row = 0,col = 0,i,j;
       long[][]M2;
         System.out.println("2.Matrix with in/out put");
         System.out.println("input row:");
             row=input.nextInt();
         System.out.println("input col:");
          col=input.nextInt();
          M2=new long[row][col];
         for(i=0;i<row;i++){
             for(j=0;j<col;j++){
                   System.out.println("Input Matrix");
                     System.out.println("Matrix["+i+"]["+j+"]:")  ; 
                   M2[i][j]=input.nextInt();
              }
          }
         System.out.println("Output Matrix");
          for(i=0;i<row;i++){
             for(j=0;j<col;j++){
                    System.out.print(M2[i][j]+"\t");
             }
               System.out.println("");
          }
    }

    void run() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
   }