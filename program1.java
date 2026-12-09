package homework2;
import java.beans.*;

/**
 *
 * @author MSI
 */
//program1 find sum of min and max for three number
import java.util.Scanner;
public class program1 extends PropertyEditorSupport {
    
    public static void main(String arg[]){
        Scanner input=new Scanner(System.in);
        int a,b,c;
        int max,min;
        System.out.println("input a:");a=input.nextInt();
          System.out.println("input b:");b=input.nextInt();
            System.out.println("input c:");c=input.nextInt();
            //find maximum
            if(a>b && a>c){
                max=a;
            }else if(b>a && b>c){
                max=b;
            }else {
                max=c;
            }
            //find minimum
            if(a<b && a<c){
                min=a;
            }else if(b<a && b<c){
                min=b;
            }else {
                min=c;
            }
              System.out.println("MIXIMUM:"+max);
                System.out.println("MINIMUM:"+min);
    }
    
}
