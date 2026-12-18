package penglyjava;
import java.beans.*;
import java.util.Arrays;
//practice 3.1 Array and collection
import java.util.Scanner;
public class practice31 extends PropertyEditorSupport {
    
    public static void main(String[] arg) {
        Scanner input=new Scanner(System.in);
        int n;
        int[] a ={10,32,45,67};
      System.out.println("input number:");n=input.nextInt();
       int[] b=new int[n]  ; 
       for(int i=0;i<b.length;i++){
           System.out.println("input b"+i+":");b[i]=input.nextInt();
       }
        System.out.println("Array of a:"+Arrays.toString(a));
               System.out.println("Array of b:"+Arrays.toString(b));

       //2.1 show list of Array (A)
       //2.2 show list of Array (B)
       System.out.println("For each of a");
       for(int x:a){
           System.out.println(x + "");
       }
       System.out.println("For each of b");
       for(int y : b){
           System.out.println(y + "");
       }
       System.out.println("Create an Arrray ");
       int n1;
       System.out.println("How many number?:"); n1=input.nextInt();
       int[] c=new int[n1];
       for(int i=0;i<c.length;i++){
           System.out.println("c"+i+":");c[i]=input.nextInt();
           System.out.println("Array of c:"+Arrays.toString(c));
       }
       int choice;
       do{
       System.out.println("\nArray operation");
       System.out.println("1.Sort 2.Update 3.Search 4.Insert 5.Delete 0.exit");
       System.out.println("Choose:");choice=input.nextInt();
       switch(choice){
           case 1:{
              System.out.println("1.Sort");
              for(int i=0;i<c.length-1;i++){
                  for(int j=0;j<c.length-1-i;j++){
                      if(c[j]>c[j+1]){
                          int tmp=c[j];
                          c[j]=c[j+1];
                          c[j+1]=tmp;
                      }
                  }     
              } System.out.println("Sort c:"+Arrays.toString(c));break;
           }
           case 2:{
                System.out.println("2.Update");
                 System.out.println("index to update:");
                int ui=input.nextInt();
                if (ui>=0 && ui<c.length){
                     System.out.println("new value:");c[ui]=input.nextInt();
                      System.out.println("Array c:"+Arrays.toString(c));
                }else {
                     System.out.println("invalid index");
                }
                break;
           }
           case 3:{
                System.out.println("Search");
                 System.out.println("Value to search:");int key=input.nextInt();
                 int found=-1;
                 for (int i=0;i<c.length;i++){
                     if(c[i] == key){
                         found=i;
                     break;
                     }
           }
                 if(found>=0){
                      System.out.println("Found an index"+found);
                 }else{
                      System.out.println("not found");
                 }break;
           }
           case 4:{
                System.out.println("Insert");
                 System.out.println("index to insert:");int is=input.nextInt();
                 if(is>=0 && is<=c.length){
                      System.out.println("value to insert:");int value=input.nextInt();
                      int[] bigger=new int[c.length+1];
                      for(int i=0;i<is;i++){
                          bigger[i+1]=c[i];
                      }
                       System.out.println("After insert:"+Arrays.toString(bigger));
                 }else{
                      System.out.println("invalid index");
                 }
                 break;
           }
           case 5:{
                System.out.println("Delete");
                 System.out.println("index to delete:");int de=input.nextInt();
                 if(de>0 && de<c.length){
                     int[] smaller=new int [c.length-1];
                     int k=0;
                     for(int i=0;i<c.length;i++){
                         if(i!=de){
                             smaller[k]=c[i];
                                     k++;
                         }
                     }
                      System.out.println("After delete:"+Arrays.toString(smaller));
                 }else{
                      System.out.println("invalid index");
                 }
                 break;
           }
           case 0:
                System.out.println("bye bye!!");break;
       }
       }while(choice!=0);
    }
    
}
