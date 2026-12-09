package penglyjava;

import java.beans.*;

/**
 *
 * @author MSI
 */
// pratice1
public class pratice1 extends PropertyEditorSupport {
    
    public static void main(String[] args) {
        System.out.println(":: Practice2:1.Use primitive type");
        System.out.println(":: int ,float ,char,String,....");
        int code;
        String name;
        char sex;
        float Salary;
        int age;
        double score;
        System.out.println("1.1. Assign value to Varriable");
        code = 1111; name ="Vutha Pengly"; sex='M';
        age=19; 
        Salary =111.1111f;
        score=168.00;
        System.out.println("output all information of variable on screen");
        System.out.println("Your id:"+code+
                "\nyour name:"+name+
                "\nyour gender:"+sex);
                System.out.println("your age:"+age);
                System.out.println("your salary:$"+Salary);
                System.out.println("your score:"+score);
    }
    
}

