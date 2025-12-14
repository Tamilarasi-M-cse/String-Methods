import java.util.*;
import java.util.Scanner;

public class StringComparision {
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
      
       
       sc.nextLine();
       System.out.println("*****STRING COMPARISION******");
       sc.nextLine();
       boolean result1 = string1.equals(string2);
       boolean result2 = string3.equals(string4);
       System.out.println("STRING 1 EQUALS TO STRING 2:"+result1);
       System.out.println("STRING 3 EQUALS TO STRING 4:"+result2);

    }
    
}
