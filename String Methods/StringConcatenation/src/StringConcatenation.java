import java.util.*;
import java.util.Scanner;
public class StringConcatenation {

    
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
       
       String joinedString1 = string1.concat(string2);
       String joinedString2 = joinedString1.concat(string3);
       String joinedString3 = joinedString2.concat(string4);
       String joinedString4 = joinedString3.concat(string5);
       
       System.out.print("CONCATENATED STRING:"+joinedString4);
       

    }
    
}
