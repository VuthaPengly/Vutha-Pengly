/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package penglyjava;
import java.util.Scanner;

/**
 *
 * @author MSI
 */
public class Penglyjava {
    Penglyjava(){
             Scanner input= new Scanner(System.in);
        //System.out.println("Hello pengly JAVA");
        //System.out.println("Enter your name:\t");
        //String name= input.nextLine();
      //   int id= input.nextInt();
        //float salary= input nextFlaot();
        //char sex =input next().charAt(0);
        //input
        System.out.println("Enter your id:"); int id= input.nextInt();
        System.out.println("Enter your salary"); float salary= input.nextFloat();
        input.nextLine();
        System.out.println("Enter your name:"); String name= input.nextLine();
        System.out.println("Enter your gender:"); char sex =input.next().charAt(0);
        //output
        System.out.println("Your id is :"+id);
        System.out.println("Your salary is :$"+salary);
        System.out.println("Your gender is :"+sex);
        System.out.println("Your name is :"+name);
        
        input.close();}

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       new Penglyjava();
    }
    
}
