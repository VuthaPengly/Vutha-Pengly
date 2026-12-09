package homework2;
import java.beans.*;
//Find discount price and payment
import java.util.Scanner;
public class program6 extends PropertyEditorSupport {
    public static void main(String[] arg) {
        Scanner input =new Scanner(System.in);
        int code,qty;
        String name;
        float payment,discount,unitprice,amount;
        System.out.println("Find Discount and Payment");
        System.out.println("input id:");code=input.nextInt();input.nextLine();
        System.out.println("input name:");name=input.nextLine();
        System.out.println("input qty:");qty=input.nextInt();
        System.out.println("input unit price:");unitprice=input.nextFloat();
         amount=unitprice*qty;
         if(amount<=300){
             discount=0;
         }else if(amount<=500){
             discount=(float)(0+(amount-300)*0.05);
         }else if(amount<=1000){
             discount=(float) ((500-300)*0.05+(amount-500)*0.1);
         }else {
             discount=(float)((500-300)*0.05+(1000-500)*0.1+(amount-1000)*0.15);
         }
         payment=amount-discount;
         System.out.println("Find discount and Payment");
         System.out.println("Id:"+code);
         System.out.println("Name:"+name);
         System.out.println("Quantity:"+qty);
         System.out.println("Unit Price:$"+unitprice);
         System.out.println("Amout:$"+amount);
         System.out.println("Discount Price:$"+discount);
         System.out.println("Payment:$"+payment);
    }
    
}
