package homework2;
import java.beans.*;
import java.util.Scanner;
public class program8 extends PropertyEditorSupport {
    public static void main(String[]arg) {
        Scanner input=new Scanner(System.in);
        int i = 0,j = 0,n,a,option,program,fact = 0;
        double sum=0;
        do{
       System.out.println("Use Loop statement"); 
       System.out.println("1. 1+2+3+..+n");
       System.out.println("2. n!");
       System.out.println("3. 1!+2!+3!+..+n!");
       System.out.println("4. 1+3+5+..+(2n-1)");
       System.out.println("5. 2+4+6+..+2n");
       System.out.println("6. 1*1+2*2+3*3+..+n*n");
       System.out.println("7. a1+a2+a3+..+an");
       System.out.println("Choose Program :");program=input.nextInt();
       System.out.println("1.For loop");
       System.out.println("2.While loop");
       System.out.println("3.do/while");
       System.out.println("4.Label loop");
       System.out.println("Choose option:");option=input.nextInt();
       switch(option){
           case 1 ->{
               System.out.println("For loop");
               switch(program){
                   case 1:{
                       System.out.println("input n:");n=input.nextInt();
                       sum=0;
                       for(i=1;i<=n;i++){
                           sum=sum+i;
                       }  System.out.println("Sum="+sum); break;
                   }
                   case 2:{
                       System.out.println("input n:");n=input.nextInt();
                       sum=0;
                       fact=1;
                       for(i=1;i<=n;i++){
                           fact=fact*i;
                       }System.out.println("fact="+fact);break;
                   }
                   case 3:{
                       System.out.println("input n:");n=input.nextInt();
                       sum=0;
                       for(i=1;i<=n;i++){
                           fact=1;
                           for(j=1;j<=i;j++){
                               fact=fact*j;
                           }
                           sum=sum+fact;
                       }System.out.println("Sum="+sum);break;
                   }
                   case 4:{
                       System.out.println("input n:");n=input.nextInt();
                       sum=0;
                       for(i=1;i<=n;i++){
                           sum = sum+(2*i-1);
                       }System.out.println("Sum="+sum);break;
                   }
                   case 5:{
                       System.out.println("input n:");n=input.nextInt();
                       sum=0;
                       for(i=1;i<=n;i++){
                           sum=sum+(2*i);
                       }System.out.println("Sum="+sum);break;
                   }
                   case 6:{
                       System.out.println("input n:");n=input.nextInt();
                       sum=0;
                       for(i=1;i<=n;i++){
                           sum=sum+(i*i);
                       }System.out.println("Sum="+sum);break;
                   }
                   case 7:{
                       System.out.println("input n:");n=input.nextInt();
                       System.out.println("input a:");a=input.nextInt();
                       sum=0;
                       for(i=1;i<=n;i++){
                           sum=sum+Math.pow(a,i);
                       }System.out.println("Sum="+sum);
                   }
               }
           }
           case 2 ->{
               System.out.println("While loop");
               switch(program){
                   case 1:{
                       System.out.println("input n:");n=input.nextInt();
                       sum=0;
                       i=1;
                       while(i<=n){
                           sum=sum+i;
                       }System.out.println("Sum="+sum);break;
                   }
                   case 2:{
                       System.out.println("input n:");n=input.nextInt();
                       sum=0;
                       fact=1;
                       while(i<=n){
                           fact=fact*i;
                       }System.out.println("Fact="+fact);break;
                   }
                   case 3:{
                       System.out.println("input n:");n=input.nextInt();
                       sum=0;
                       i=1;
                       while(i<=n){
                           fact=1;
                       }while(j<=i){
                           fact=fact*j;
                           j++;
                       }sum=sum+fact;
                       i++;
                       System.out.println("Sum="+sum);break;
                   }
                   case 4:{
                       System.out.println("input n:");n=input.nextInt();
                       sum=0;
                       i=1;
                       while(i<=n){
                           sum=sum+(2*i-1);i++;
                       }System.out.println("Sum="+sum);break;
                   }
                   case 5:{
                       System.out.println("input n:");n=input.nextInt();
                       sum=0;
                       while(i<=n){
                           sum=sum+(2*i);i++;
                       }System.out.println("Sum="+sum);break;
                   }
                   case 6:{
                       System.out.println("input n:");n=input.nextInt();
                       sum=0;
                       i=1;
                       while(i<=n){
                           sum=sum+(i*i);i++;
                       }System.out.println("Sum="+sum);break;
                   }
                   case 7:{
                       System.out.println("input n:");n=input.nextInt();
                       System.out.println("input a:");a=input.nextInt();
                       while(i<=n){
                       sum=sum+Math.pow(a,i);i++;
                    } System.out.println("Sum="+sum);break;
               }
           }
        }
               case 3->{
               System.out.println("Do/while loop");
               switch(program){
                   case 1:{
                       System.out.println("input n:");n=input.nextInt();
                       sum=0;
                       i=1;
                       do{
                           sum=sum+i;
                       }while(i<=n);
                      System.out.println("Sum="+sum); break;
                   }
                   case 2:{
                       System.out.println("input n:");n=input.nextInt();
                       fact=1;
                       do{
                          fact=fact*i;i++;
                       }while(i<=n);
                        System.out.println("fact="+fact);break;
                   }
                   case 3:{
                        System.out.println("input n:");n=input.nextInt();
                        fact=1;
                        sum=0;
                        do{
                            fact=1;
                            j=1;
                            do{
                            fact=fact*i;
                            j++;
                        }while(j<=i);
                            sum=sum+fact;
                            i++;
                       } while(i<=n);
                     System.out.println("Sum="+sum);break;
                   }
                   case 4:{
                        System.out.println("input n:");n=input.nextInt();
                        i=1;
                        do{
                            sum=sum+(2*i-1);
                        }while(i<=n);
                         System.out.println("Sum="+sum);break;
                   }  
                   case 5:{
                        System.out.println("input n:");n=input.nextInt();
                        i=1;
                        do{
                            sum=sum+(2*i);
                        }while(i<=n);
                         System.out.println("Sum="+sum);break;
                   }
                   case 6:{
                        System.out.println("");n=input.nextInt();
                        i=1;
                        do{
                            sum=sum+(i*i);
                        }while(i<=n);
                         System.out.println("Sum="+sum);break;
                   }  
                   case 7:{
                        System.out.println("input n:");n=input.nextInt();
                         System.out.println("input a:");a=input.nextInt();
                        i=1;
                        do{
                            sum=sum+Math.pow(a,i);
                        }while(i<=n);
                         System.out.println("Sum="+sum);break;
                   }
              }
           }
               case 4->{
                    System.out.println("Label loop");
                    switch(program){
                        case 1:{
                             System.out.println("input n:");n=input.nextInt();
                             sum=0;
                             i=1;
                             loop1:
                             while(i<=n){
                                 sum=sum+i;
                                 i++;
                             } System.out.println("Sum="+sum);break;
                        }
                        case 2:{
                             System.out.println("input n:");n=input.nextInt();
                             sum=0;
                             i=1;
                             loop2:
                             while(i<=n){
                                 fact=fact*i;
                                 i++;
                             } System.out.println("fact="+fact);break;
                        }
                        case 3:{
                             System.out.println("input n:");n=input.nextInt();
                             sum=0;
                             i=1;
                             loop3:
                             while(i<=n){
                                 fact=1;
                                 j=1;
                                 loop4:
                                 while(j<=i){
                                     fact=fact*j;
                                     j++;
                                 }
                                 sum=sum+fact;
                                 i++;
                             } System.out.println("Sum="+sum);break;
                        }
                        case 4:{
                             System.out.println("input n:");n=input.nextInt();
                             sum=0;
                             i=1;
                             loop5:
                             while(i<=n){
                                 sum=sum+(2*i-1);
                                 i++;
                             } System.out.println("Sum="+sum);break;
                        }
                        case 5:{
                             System.out.println("");n=input.nextInt();
                             sum=0;
                             i=1;
                             loop6:
                             while(i<=n){
                                 sum=sum+(2*i);
                                 i++;
                             } System.out.println("Sum="+sum);break;
                        }
                        case 6:{
                             System.out.println("input n:");n=input.nextInt();
                             sum=0;
                             i=1;
                             loop7:
                             while(i<=n){
                                 sum=sum+(i*i);
                             } System.out.println("Sum="+sum);break;
                        }
                        case 7:{
                             System.out.println("input n:");n=input.nextInt();
                              System.out.println("input a:");a=input.nextInt();
                              sum=0;
                              i=1;
                              a=1;
                              loop8:
                              while(i<=n){
                                  sum=sum+Math.pow(a,i);
                                  i++;
                              } System.out.println("Sum="+sum);break;
                        }
                    }
               }
                case 9->{
                   System.out.println("Exit");break;
               }
              
           }
         }while(program!=9);
    }
}