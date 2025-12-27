import java.util.*;

public class SimpleCalculator{
    public static void main(String[]args){
        // take user input
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a :");
        int a = sc.nextInt();
         System.out.println("enter b :");
        int b = sc.nextInt();
         System.out.println("enter operator :");
        char operator = sc.next().charAt(0);
        //perform calculation usinf switch
        
    switch(operator){
     case'+':System.out.println(a+b);
             break;
     case '-': System.out.println(a-b);
                break;
      case '*' : System.out.println(a*b);         
                   break;
      case '/' :System.out.println(a/b);            
                    break;
      default :System.out.println("smart calculator");    

        }

    }
}