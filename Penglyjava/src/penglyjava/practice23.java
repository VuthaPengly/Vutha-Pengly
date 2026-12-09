/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Beans/PropertyEditor.java to edit this template
 */
package penglyjava;

import java.beans.*;

/**
 *
 * @author MSI
 */
import java.util.Scanner;
public class practice23 extends PropertyEditorSupport {
    
    public static void main(String arg[]) {
        Scanner input =new Scanner(System.in);
        int n,i,code,k;
        int sum;
        System.out.println("Practice2.3 x.Find Sum of 1+2+3+...+n");
        System.out.println("input n:");n=input.nextInt();
        do{
            System.out.println("1.For loop,\n2.While loop,\n3.Do/while,\n4.Label loop,\n9.exit");
        System.out.println("Chooes Option: ");
        code=input.nextInt();
        sum=0;
        switch(code){
            case 1 -> {
                for(i=1;i<=n;i++){
                    sum=sum+i; 
                }
                System.out.println("Sum:"+sum);
                }
            case 2 -> {
                i=1;
                while(i<=n){
                    sum=sum+i;
                    i++;
                }
                System.out.println("Sum:"+sum);
                }
            case 3 -> {
                i=1;
                do{
                    sum=sum+i;i++;
                }while(i<=n);System.out.println("Sum:"+sum);
                }
           case 4 -> {
               sum=0;
               Outer:
               for(i=1;i<=n;i++){
                   for(k=1;k<=n;k++){
                       sum=sum+i;
                       i++;
                       if(k>i){
                           System.out.println();continue Outer;}
                   }
               }
               System.out.println("Sum="+sum);
                }
        case 9->{
               System.out.println("Exit");break;
        }       
        }
        } while(code!=9);
    }
    
}
