package homework2;
import java.beans.*;
//payment 
import java.util.Scanner;
public class program4 extends PropertyEditorSupport {
    
    public static void main(String[] arg){
        Scanner input=new Scanner(System.in);
        int code;
        float oldcounter, newcounter,consumption,payment = 0;
        String name;
        System.out.println("Payment");
        System.out.println("input id:");code=input.nextInt();input.nextLine();
        System.out.println("input name:");name=input.nextLine();
        System.out.println("input old counter:");oldcounter=input.nextFloat();
        System.out.println("input new counter:");newcounter=input.nextFloat();
        consumption=newcounter-oldcounter;
        if(consumption<=50){
            payment=consumption*550;
        }else if(consumption<=100){
            payment=consumption*610;
        }else if(consumption<=200){
            payment=consumption*710;
        }else {
            payment=consumption*830;
        }
        //
         System.out.println("Payment");
          System.out.println("id:"+code+"\nname:"+name);
           System.out.println("Old counter:"+oldcounter+"kwh");
            System.out.println("New counter:"+newcounter+"kwh");
             System.out.println("Payment:"+payment+"Riel");
    }
    
}
