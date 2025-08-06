import java.util.*;
//import java.io.*;
public class Converting {
    public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         System.out.println("enter a value:");
         int a = sc.nextInt();
         String str = String.valueOf(a);
         System.out.println("int to string value"+str);
         sc.nextLine();
         System.out.println("enter the string:");
         String str1 = sc.nextLine();
         int result =Integer.parseInt(str1);
         System.out.println(result);
         sc.close();
    }
}
