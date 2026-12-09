package homework2;
import java.beans.*;
//Change dollar to reiland reil to dollar
import java.util.Scanner;
public class program7 extends PropertyEditorSupport {
    
    public static void main(String[] arg){
        Scanner input=new Scanner(System.in);
        int option;
         float dollars,reil;       
        System.out.println("1.Change Dollars to Reil,\n2.Change Reil to Dollars");
        System.out.println("Choose option:");option=input.nextInt();
            switch(option){
                case 1 : 
                    System.out.println("Input dollars($):");dollars=input.nextFloat();
                    reil=dollars*4000;
                    System.out.println("Reil:"+reil+"reil");
                    break;
                case 2 :
                    System.out.println("Input Reil(reil):");reil=input.nextFloat();
                    dollars=reil/4200;
                     System.out.printf("Dollars:%.3f$",dollars);
                     break;

            }    
    }
    
}
