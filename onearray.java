/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Beans/Bean.java to edit this template
 */
package penglyjava;

import java.beans.*;
import java.util.Arrays;
import java.util.Scanner;
/**
 *
 * @author MSI
 */
//onearray
public class onearray  {
    
    public static void main(String[] arg){
        Scanner input=new Scanner(System.in);
              System.out.println("Number of Array:");
        int n = input.nextInt();
        int[] c = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("number" + (i + 1) + ":");
            c[i] = input.nextInt();
        }
        System.out.println("Array of c:" + Arrays.toString(c));
    }

    void run() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}