package penglyjava;
import java.util.Scanner;
import java.util.Arrays;
public class classmatrix {
   public static void main(String[] args){
       onearray one= new onearray();
       twoarray two=new twoarray();
      one.s();
       two.s();
    }
}
class onearray{
void s(){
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
}
class twoarray{
void s(){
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

}