import java.util.*; 

public class calculator{
    public static void main(String[] args) {
        System.out.println("   CAlCUlATOR FOR BASIC OPERATIONS  ");
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter what operation you like to do:");
        char operator= sc.next().charAt(0);
        System.out.println("Enter two number you want to operate:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int result;

        if(operator=='+')
            result=a+b;
        else if(operator=='-')
            result=a-b;
        else if(operator=='*')
            result=a*b;
        else if (operator=='/')
            result=a/b;
        else{
            System.out.println("Invalid input");
             return;}
        System.out.println(result);
    }

}