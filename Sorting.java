import java.util.*;
import java.io.*;
public class Sorting{
static int max =0;
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array:");
        int size = sc.nextInt();
        int arr[]= new int[size];
        System.out.println("enter the elements into array:");
        //sc.close();
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println("elements numeric after sorting:");
        for(int x:arr){
            System.out.print(x+" ");
        }
        System.out.println();
        System.out.println("enter the size of array that to store string elements:");
        int n = sc.nextInt();
        sc.nextLine();
        String arr1[]= new String[n];
        System.out.println("enter the string elements");
        for(int i=0;i<n;i++){
            arr1[i]= sc.next();
        }
        sc.close();
        //System.out.println(arr1.length);
        //System.out.println(arr1[0]);
         for(int i=0;i<arr1.length;i++){
            for(int j=i+1;j<arr1.length;j++){
                char ch = arr1[i].charAt(0);
                char ch1 = arr1[j].charAt(0);
                if((int)ch>(int)ch1){
                    String temp= arr1[i];
                    arr1[i]=arr1[j];
                    arr1[j]=temp;

                }

            }
         }
         System.out.println("string elements arfter sorting");
         for(String x:arr1){
            System.out.print(x+" ");
         }
    }
}