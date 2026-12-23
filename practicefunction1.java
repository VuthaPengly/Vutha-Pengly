package function;
import java.beans.*;
import java.util.Scanner;
//chapter 4 function
public class practicefunction1  {
    
    public static void area1() {
        Scanner input=new Scanner(System.in);
        System.out.println("Create function:Area1,Area2,Area3,Area4");
         System.out.println("Area1");
        float l,w,area;
         System.out.println("Input L:");l=input.nextFloat();
          System.out.println("Input W:");w=input.nextFloat();
          area=l*w;
           System.out.println("area of rectangle:"+area);
    }
    public static float  area2(float length,float width){
        Scanner input=new Scanner(System.in);
        float area;
         System.out.println("Area2");
          System.out.println("Input length:");length=input.nextFloat();
           System.out.println("Input width:");width=input.nextFloat();
           area=length*width;
         System.out.println("Area2 of rectangle:"+area);
         return area;
    }
    public static void area3(float length,float width){
        Scanner input=new Scanner(System.in);
         System.out.println("input length:");length=input.nextFloat();
          System.out.println("input width:");width=input.nextFloat();
          float area=length*width;
           System.out.println("Area3 of rectangle:"+area);
    }
    public static float area4(){
        Scanner input=new Scanner(System.in);
         System.out.println("input length:");float length=input.nextFloat();
          System.out.println("input width:");float width=input.nextFloat();
          float area=length*width;
           System.out.println("Area4 of rectangle:"+area);
           return area;
    }
    public static int menu(){
        Scanner input=new Scanner(System.in);
        System.out.println("Caculate area of rectangel");
        System.out.println("area1:static method without parameter");
        System.out.println("area2:non-static method with parameter");
        System.out.println("area3:static method with parameter");
        System.out.println("area4:staic methog without parameter");
        System.out.println("Please Choose");
        System.out.println("1.Area1");
        System.out.println("2.Area2");
        System.out.println("3.Area3");
        System.out.println("4.Area4");
         System.out.println("5.Exit");
        System.out.println("choose option:");int option=input.nextInt();
                   switch(option){
                       case 1:{
                           area1();
                           break;
                       }
                       case 2:{
                           practicefunction1 f=new practicefunction1();
                           f.area2(0,0);
                       }
                       case 3:{
                           area3(0,0);
                           break;
                       }
                       case 4:{
                           area4();
                           break;
                       }
                   }
                   return option;
    }
                   
                   public static void main(String[] args){
                       int option;
                       do{
                           option=menu();
                       }while(option!=5);
                   }

                       
   
}

  
