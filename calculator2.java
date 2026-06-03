import java.util.Scanner;


public class calculator2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String input = sc.nextLine();
        input=input.replaceAll("//s+","");

        int operatorindex=-1;
        String operator="";

        if(input.contains("+")){
            operator="+";
            operatorindex=input.indexOf("+");
        }
        else if(input.contains("-")){
            operator="-";
            operatorindex=input.indexOf("-");
        }
        else if(input.contains("/")){
            operator="/";
            operatorindex=input.indexOf("/");
        }
        else if(input.contains("*")){
            operator="*";
            operatorindex=input.indexOf("*");
        }
        if(operatorindex==-1){
            System.out.println("Invalid index");
            return;
        }

        String part1=input.substring(0,operatorindex);
        String part2=input.substring(operatorindex+1);

        int num1=Integer.parseInt(part1);
        int num2=Integer.parseInt(part2);
        int r=0;
        switch (operator) {
            case "+":
                 r=num1+num2;
                break;
            case "-":
                 r=num1-num2;
                 break;
            case "/":
                r=num1/num2;
                break;
            case "*":
                r=num1*num2;
                break;         
            default:
                break;
        }
        System.out.println("Result="+r);
    }
}
