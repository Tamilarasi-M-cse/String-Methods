import java.util.*;
import java.util.Scanner;
public class StringLength {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
       System.out.print("Enter a String 1:");
       String string1 = sc.nextLine();
       System.out.print("Enter a String 2:");
       String string2 = sc.nextLine();
       System.out.print("Enter a String 3:");
       String string3 = sc.nextLine();
       System.out.print("Enter a String 4:");
       String string4 = sc.nextLine();
       System.out.print("Enter a String 5:");
       String string5 = sc.nextLine();
       System.out.println("*****LENGTH OF THE STRINGS*****");
       int length1 = string1.length();
       int length2 = string2.length();
       int length3 = string3.length();
       int length4 = string4.length();
       int length5 = string5.length();
       System.out.println("STRING 1 LENGTH:"+length1);
       System.out.println("STRING 2 LENGTH:"+length2);
       System.out.println("STRING 3 LENGTH:"+length3);
       System.out.println("STRING 4 LENGTH:"+length4);
       System.out.println("STRING 5 LENGTH:"+length5);
    }
    
}
