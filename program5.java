
package homework2;
import java.beans.*;
//find bonus and salary
import java.util.Scanner;
public class program5 extends PropertyEditorSupport {
    
    public static void main(String[] arg) {
        Scanner input=new Scanner(System.in);
        int code;
        String name;
        float basedsalary,hours;
        double bonus=0;
        double salary=0;
        System.out.println("Find Bonus and salary");
        System.out.println("input id:");code=input.nextInt();input.nextLine();
        System.out.println("input name:");name=input.nextLine();
        System.out.println("input based salary:");basedsalary=input.nextFloat();
        System.out.println("input hours:");hours=input.nextFloat();
        if(hours>0 && hours<=160){
            bonus=0;
        }else if(hours<=170){
            bonus=(hours-160)*0.5;
        }else if(hours<=180){
            bonus=(10*0.5)+((hours-170)*1.0);
        }else {
            bonus=(10*0.5)+(10*1.0)+((hours-180)*1.5);
        }
        salary=basedsalary+bonus;
        System.out.println("Salary detail");
         System.out.println("Id:"+code);
          System.out.println("Name:"+name);
           System.out.println("Based Salary:$"+basedsalary);
            System.out.println("Hours:"+hours);
             System.out.println("Bonus:$"+bonus);
              System.out.println("Final Salary:$"+salary);
    }
    
}
