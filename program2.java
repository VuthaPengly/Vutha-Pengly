package homework2;
import java.beans.*;
import static java.lang.Math.sqrt;
/**
 *
 * @author MSI
 */
//Second degree ax2+bx+c=0
import java.util.Scanner;
public class program2 extends PropertyEditorSupport {
    
    public static void main(String arg[]) {
        Scanner input=new Scanner (System.in);
        int a,b,c;
        float delta,x1,x2;
          System.out.println("Second degree ax2+bx+c=0");
            System.out.println("inpt a:");a=input.nextInt();
              System.out.println("input b:");b=input.nextInt();
                System.out.println("input c:");c=input.nextInt();
                if(a==0){
                    if(b==0){
                        if(c==0){
                      System.out.println("Equation has many roots");
                }else{
                      System.out.println("Invaild Equation");
                        }
                }else{
                        x1=(float) (-1.0*c/b);
                          System.out.println("First equation has x1="+x1);
                        }
                }else {
                    delta=b*b-4*a*c;
                    if(delta<0){
                          System.out.println("second equation has no root");
                    }else if(delta==0){
                    x2=(float)(-1.0*b)/2*a;
                      System.out.println("Second equation has double roots x1=x2= "+x2);
                    }else {
                        x1=(float) ((-b-sqrt(delta))/(2*a));
                        x2=(float) ((-b+sqrt(delta))/(2*a));
                          System.out.println("Second equation has two roots");
                            System.out.printf("x1=%.3f",x1);
                              System.out.printf("\nx2=%.3f",x2);
                    }
                }
        
    }
    
}
