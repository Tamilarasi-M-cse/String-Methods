import java.util.*;
import java.util.Scanner;


public class StringFunction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String:");
        String str1 = sc.nextLine();
        System.out.println("*****STRING FUNCTIONS*****");
        System.out.println("1.String contains");
        System.out.println("2.String Split");
        System.out.println("3.String CharAt");
        System.out.println("4.String Lowercase");
        System.out.println("5.String Uppercase");
        System.out.println("6.String Reverse");
        System.out.print("Enter an option:");
        int option = sc.nextInt();
        switch(option)
        {
            case 1:
                boolean result = str1.contains("Java");
                System.out.println(result);
                break;
            case 2:
                 String[] Split = str1.split(" ");
                 System.out.print("result = ");
                 for (String str : Split) {
               System.out.print(str + ", ");
                 }
                 break;
            case 3:
               System.out.println(str1.charAt(2));
               break;
            case 4:
                System.out.println(str1.toLowerCase());
                break;
            case 5:
                System.out.println(str1.toUpperCase());
                break;
            case 6:
                String Reversed = "";
                for (int i = 0; i < str1.length(); i++) {
               Reversed = str1.charAt(i) + Reversed;
                         }
                System.out.println("Reversed String:"+Reversed);
                break;
            default:
               System.out.print("Enter a correct option");
        
        }
    }
    
}
