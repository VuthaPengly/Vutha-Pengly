package penglyjava;
import java.beans.*;
import java.util.Scanner;
import java.util.Arrays;
//chapter 3 array and collection programA
public class programA extends PropertyEditorSupport {
    
    public static void main(String[] arg) {
        Scanner input=new Scanner(System.in);
        int i,choose,option;
        int A[]={12,45,34,56,30};
        System.out.println("Welcome to Program A");
        System.out.println("Number of array B:");int n=input.nextInt();
         int B[]=new int[n];
        for(i=0;i<n;i++){
        System.out.println("input array B["+i+"]:");B[i]=input.nextInt();
        }
        System.out.println("1.1 Assign list if array A");
        System.out.println("Array A:"+Arrays.toString(A));
        System.out.println("Array B:"+Arrays.toString(B));
        do{
             System.out.println("list of Array A");
        System.out.println("1.Search 2.Sort 3.Update 4.Insert 5.Delete 0.Exit");
        System.out.println("Choose the option:");choose=input.nextInt();
        switch(choose){
            case 1:{
                System.out.println("1.Search");
                 System.out.println("Value to search:");int val=input.nextInt();
                 int found=-1;
                 for(i=0;i<A.length;i++){
                     if(A[i]==val){
                        found=i;
                        break;
                     }
                 }
                     if(found>=0){
                          System.out.println("Found an index:"+found);
                     }else{
                          System.out.println("Not found");
                     }break;
                 }
            case 2:{
                 System.out.println("2.Sort");
                 for(i=0;i<A.length-1;i++){
                     for(int j=0;j<A.length-1-i;j++){
                        if(A[j]>A[j+1]){
                            int tmp=A[j];
                            A[j]=A[j+1];
                            A[j+1]=tmp;
                        } 
                     }
                 }
                  System.out.println("after sort:"+Arrays.toString(A));break;
            }
            case 3:{
                 System.out.println("3.Update");
                  System.out.println("index to update:");int up=input.nextInt();
                  if(up>=0 && up<A.length){
                       System.out.println("value to update:");A[up]=input.nextInt();
                        System.out.println("Array A:"+Arrays.toString(A));
                  }else{
                       System.out.println("invalid index");
                  }
                  break;
            }
            case 4:{
                 System.out.println("4.Insert");
                  System.out.println("index to insert");int in=input.nextInt();
                  if(in>=0 && in<=A.length){
                       System.out.println("value to insert:");int value=input.nextInt();
                       int bigger[]=new int[A.length+1];
                      for(i=0;i<in;i++){
                          bigger[i]=A[i];
                      }
                      bigger[in]=value;
                      for(i=in;i<A.length;i++)
                          bigger[i+1]=A[i];
                       System.out.println("After insert"+Arrays.toString(bigger));
                  }else{
                       System.out.println("invalid index");
                  }
                  break;
            }
            case 5:{
                 System.out.println("5.Delete");
                  System.out.println("index to delete:");int de=input.nextInt();
                  if(de>=0 && de<=A.length){
                      int smaller[]=new int[A.length-1];
                      for(i=0;i<de;i++){
                          smaller[i]=A[i];
                      }
                      for(i=de+1;i<A.length;i++){
                          smaller[i-1]=A[i];
                      }
                       System.out.println("after delete:"+Arrays.toString(smaller));
                  }else{
                       System.out.println("invalid index");
                  }
                  break;
            }
            case 0:{
                 System.out.println("Bye bye");break;
            }
        }
        }while(choose!=0);
        do{
                   System.out.println("list of Array B");
                   System.out.println("Array B:"+Arrays.toString(B));
        System.out.println("1.Search 2.Sort 3.Update 4.Insert 5.Delete 0.Exit");
        System.out.println("Choose the option:");option=input.nextInt();
        switch(option){
            case 1:{
                System.out.println("1.Search");
                System.out.println("Value to search:");int val=input.nextInt();
                int found=-1;
                for(i=0;i<B.length;i++){
                    if(B[i]==val){
                        found=i;break;
                    }
                }
                    if(found>=0){
                          System.out.println("Found an index:"+found);
                    }else{
                          System.out.println("not found");
                    }break;
            }             
            case 2:{
                  System.out.println("2.Sort");
                  for(i=0;i<B.length-1;i++){
                      for(int j=0;j<B.length-i-1;j++){
                          if(B[j]>B[j+1]){
                              int tmp=B[j];
                              B[j]=B[j+1];
                              B[j+1]=tmp;
                          }
                      }
                  }
                    System.out.println("After sort:"+Arrays.toString(B));break;
            }
            case 3:{
                  System.out.println("3.Update");
                    System.out.println("index to update:");int up=input.nextInt();
                    if(up>=0 && up<=B.length){
                          System.out.println("Value to update:");B[up]=input.nextInt();
                            System.out.println("After update:"+Arrays.toString(B));  
                    }else{
                          System.out.println("invalid index");
                    }break;
            }
            case 4:{
                  System.out.println("4.Insert");
                    System.out.println("index to insert:");int in=input.nextInt();
                    if(in>=0 && in<=B.length){
                          System.out.println("value to insert:");int val=input.nextInt();
                          int bigger[]=new int[B.length+1];
                          for(i=0;i<in;i++){
                              bigger[i]=B[i];
                          }
                          bigger[i]=val;
                          for(i=in;i<B.length;i++){
                              bigger[i+1]=B[i];
                          }
                            System.out.println("After insert:"+Arrays.toString(bigger));
                    }else{
                          System.out.println("invalid index");
                    }break;
            }
            case 5:{
                  System.out.println("5.Delete");
                    System.out.println("index to delete:");int de=input.nextInt();
                    if(de>=0 && de<=B.length){
                        int smaller[]=new int[B.length-1];
                        for(i=0;i<de;i++){
                            smaller[i]=B[i];
                        }
                        for(i=de+1;i<B.length;i++){
                            smaller[i-1]=B[i];
                        }
                          System.out.println("after delete"+Arrays.toString(smaller));
                    }
                    break;
            }
            case 0:
                  System.out.println("Bye bye!");break;
        }
        }while(option!=0);
        // Array of Matrix
        int j;
          int[][] AA={{10,20,30,40},{11,22,33,44},{21,31,41,51}};
          int nn;
        int col = 0;
        int row = 0;
            System.out.println("4.Create list of Array(Matrix)");
              System.out.println("input row:");row=input.nextInt();
                System.out.println("input col:");col=input.nextInt();
                 long [][] bb=new long[row][col];
                for(i=0;i<row;i++){
                    for(j=0;j<col;j++){
                          System.out.print("Matrix B["+i+"]["+j+"]:");bb[i][j]=input.nextLong();   
                    }
          }
                  System.out.println("Output Matrix B");
                for(i=0;i<AA.length;i++){
                    for(j=0;j<AA.length;j++){
                          System.out.print(AA[i][j]+"\t");
                    }
                      System.out.println("");
                }
                  System.out.println("Output Matrix B");
                  for(i=0;i<bb.length;i++){
                      for(j=0;j<bb.length;j++){
                            System.out.print(bb[i][j]+"\t");
                      }
                        System.out.println("");
                  }
    }
    
}
