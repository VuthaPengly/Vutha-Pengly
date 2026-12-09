package homework2;
import java.beans.*;
//find Grade and average
import java.util.Scanner;
public class program3 extends PropertyEditorSupport {
    
    public static void main(String[] arg) {
     Scanner input=new Scanner(System.in);
     int a,c,e;
     String grade;
     float average;
     System.out.println("Find Grade And Average");
     System.out.println("input algebra:");a=input.nextInt();
     System.out.println("input computer:");c=input.nextInt();
     System.out.println("input english:");e=input.nextInt();
     average=(a+c+e)/3;
          // Algebra
if(a<50)
    System.out.println("Algebra got grade F");
else if(a<60)
    System.out.println("Algebra got grade E");
else if(a<70)
    System.out.println("Algebra got grade D");
else if(a<80)
    System.out.println("Algebra got grade C");
else if(a<85)
    System.out.println("Algebra got grade B");
else
    System.out.println("Algebra got grade A");

// Computer
if(c<50)
    System.out.println("Computer got grade F");
else if(c<60)
    System.out.println("Computer got grade E");
else if(c<70)
    System.out.println("Computer got grade D");
else if(c<80)
    System.out.println("Computer got grade C");
else if(c<85)
    System.out.println("Computer got grade B");
else
    System.out.println("Computer got grade A");

// English
if(e<50)
    System.out.println("English got grade F");
else if(e<60)
    System.out.println("English got grade E");
else if(e<70)
    System.out.println("English got grade D");
else if(e<80)
    System.out.println("English got grade C");
else if(e<85)
    System.out.println("English got grade B");
else
    System.out.println("English got grade A");
     System.out.println("Average:"+average);
     if(average<50){
         System.out.println("You got grade F");
     }else if(average<60){
         System.out.println("YOu got grade E");
     }else if(average<70){
         System.out.println("You got grade D");
     }else if(average<80){
         System.out.println("You got grade C");
     }else if(average<85){
         System.out.println("You got grade B");
     }else {
         System.out.println("You got grade A");
     }
    }
    
}