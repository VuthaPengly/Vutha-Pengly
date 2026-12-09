    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package penglyjava;

/**
 *
 * @author MSI
 */
//practice1 assign value to varriable
/*public class practice2 {
    public static void main (String arg[]){
        System.out.println("=======================");
        int Id; String Name;  char Sex; int Age;
        String Tel;double score;float data1;float data2;
        System.out.println("x: 1. Assign value to varriable");
        Id = 1111; Name ="Vutha Pengly"; Sex ='M';Age=19;
        score = 11.111; 
        Tel ="070354943";
        data1=3.33345f;data2=(float)99.55;
        System.out.println("Output informantion of varriable on screen");
        System.out.println("ID:"+Id+"\tName:"+Name);
        System.out.println("Gender:"+Sex+"\tAge:"+Age);
        System.out.println("Score:"+score);
        System.out.println("Tel:"+Tel);
        System.out.println("Data1:"+data1+"\nData2:"+data2);
    }
    
}*/
//practice2 input value to all varriable from keyboard
/*
import java.util.Scanner;
public class practice2{
     public static void main (String arg[]){
           Scanner input = new Scanner(System.in);
         System.out.println("x:2 . Input value to varriable from keyboard");
           //input
        System.out.println("Enter your id:"); int id= input.nextInt();
        System.out.println("Enter your score"); float score= input.nextFloat();
        input.nextLine();
        System.out.println("Enter your name:"); String name= input.nextLine();
        System.out.println("Enter your gender:"); char sex =input.next().charAt(0);
        System.out.println("Enter your age:"); int age=input.nextInt();
        System.out.println("Enter your data:"); float data=input.nextFloat();
        //output
        System.out.println("Your id is :"+id);
        System.out.println("Your score is:"+score);
        System.out.println("Your name is:"+name);
        System.out.println("Your gender is:"+sex);
        System.out.println("Your age is:"+age);
        System.out.println("Your data is:"+data);
        
     }
}
/*
//prictice 3 java of rectangle or cricle
import java.util.Scanner;
public class practice2{
    public static void main (String arg[]){
        Scanner input= new Scanner (System.in);
        Float A;
        System.out.println("x::3 . Java of Rectangle or cricle");
        System.out.println("input lenght:"); float L = input.nextFloat();
        System.out.println("input width:"); float W=input.nextFloat();
        A=L*W;
        System.out.println("Area of rectangle is"+A);
        
    }
}*/
/*
//practice 4 information of teacher
import java.util.Scanner;
public class practice2{
    public static void main(String arg[]){
        Scanner input=new Scanner(System.in);
        float salary;
        System.out.println("Information of Teacher");
         System.out.println("Teacher name:");String name=input.nextLine();
          System.out.println("Hours for work:");int hours=input.nextInt();
           System.out.println("Rate for work:");Float rate=input.nextFloat();
           salary=hours*rate;
            System.out.println("Show information of teacher");
             System.out.println("Teacher name:"+name+"\nHours:"+hours+"\nRate:"+rate+"\nSalary:$"+salary);
    }
}*/
/*
//practice 5 show number of money
import java.util.Scanner;
public class practice2{
    public static void main(String arg[]){
        Scanner input=new Scanner(System.in);
        String id,staffname;
        int salary,s,n100,n50,n20,n10,n5,n1;
        System.out.println("Show number of money");
        System.out.println("Input staff Id:"); id=input.nextLine();
        System.out.println("Input staff Name:");staffname=input.nextLine();
        System.out.println("Input salary:");salary=input.nextInt();
        n100=salary/100;s=salary%100;
         n50=s/50;s=s%50;
         n20=s/20;s=s%20;
         n10=s/10;s=s%10;
         n5=s/5;s=s%5;
         n1=s/1;s=s%1;
         //output
         System.out.println("ID:"+id+"\tStaffname:"+staffname);
         System.out.println("Salary:"+salary+"\n$100="+n100);
         System.out.println("$50:"+n50+"\t$20:"+n20);
         System.out.println("$10:"+n10+"\t$5:"+n5+"\t$1:"+n1);
    }
}*/
/*
//practice2.1 Find MAX AND MIN
import java.util.Scanner;
public class practice2{
public static void main(String arg[]){
    Scanner input=new Scanner(System.in);
    int px,py;
    System.out.println("px:");px=input.nextInt();
     System.out.println("py:");py=input.nextInt();
     if(px>py){
          System.out.printf("Max:%d\tMin:%d",px,py);
     }else{
          System.out.printf("Max:%d\tMin:%d",py,px);
     }
   }
}*/

//practice2.2 showing information and tax
import java.util.Scanner;
public class practice2{
 public static void main(String arg[]){
     Scanner input=new Scanner(System.in);
     String name;
     int id,salary,hours;
     float total,rate;
     double tax=0;
     double income=0;
     System.out.println("id:");id=input.nextInt();input.nextLine();
      System.out.println("name:");name=input.nextLine();
       System.out.println("salary:");salary=input.nextInt();
       System.out.println("hours:");hours=input.nextInt();
        System.out.println("rate:");rate=input.nextFloat();
        total=salary+(hours*rate);
        if(total<=120){
            tax=total*(0.0/100);
        }
        else if(total<=350){
            tax=(total-120)*(4.0/100);
        }
        else if(total<=500){
            tax=(350-120)*0.04+(total-350)*(7.0/100);
        }
        else if(total>850){
     tax=(350-120)*0.04+(500-350)*0.07+(total-500)*(9.0/100);
        }
        else {
        tax=(350-120)*0.04+(500-350)*0.07+(850-500)*0.09+(total-850)*(1.5/100);
        }
        income=total-tax;
         System.out.println("Id:"+id+"\tName:"+name);
          System.out.println("Salary:$"+salary+"\tHours:"+hours+"\tRate:"+rate);
           System.out.println("Total:$"+total);
           System.out.printf("Tax:$%.3f",tax);
           System.out.printf("\nIncome:$%.3f",income);
 }
}



