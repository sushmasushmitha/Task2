import java.util.*;
import java.io.*;
public class CheckString {
      static boolean found=false;
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the string:");
        String str = sc.nextLine();
        System.out.println("enter the size of array:");
        int n = sc.nextInt();
        
        String arr[]= new String[n];
        System.out.println("enter the string elements into array:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.next();
        }
        sc.close();
        int sum=0;
        for(int i=0;i<str.length();i++){
          sum+=(int)str.charAt(i);
       }
       System.out.println(sum);
       
       for(int j=0;j<arr.length;j++){
      
            int result=0;
            String str1 = arr[j];
            for(int k=0;k<str1.length();k++){
                result+=(int)str1.charAt(k);
            }
            if(result==sum){
               System.out.println("yes the array contains string");
               found=true;
               break;
            }
       }
       if(!found)
          System.out.println("given string not present in array");
    }
}
