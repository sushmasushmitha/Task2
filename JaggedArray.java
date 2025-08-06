import java.util.*;
//import java.io.*;
public class JaggedArray {
    public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         System.out.println("enter the size of rows");
         int rows = sc.nextInt();
         int arr[][]= new int[rows][];
         for(int i=0;i<rows;i++){
            System.out.println("enter the number of coloumns for row:"+" "+i);
            int col = sc.nextInt();
            arr[i]=new int[col];
            System.out.println("enter "+col+" "+"elements for row"+" "+i+":");
            for(int j=0;j<col;j++){
            arr[i][j]=sc.nextInt();
            }
         }
         sc.close();
         System.out.println("jagged array elements:");
         for(int x[]:arr){
            for(int y:x){
                System.out.print(y+" ");
            }
            System.out.println();
         }
    }
}
