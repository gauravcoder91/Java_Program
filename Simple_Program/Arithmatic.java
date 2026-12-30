

import java.util.Scanner;
public class Arithmatic {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a,b;
        char op;
        System.out.print("Enter a");
        a=sc.nextInt();
        System.out.print("Enter b");
        b=sc.nextInt();
        System.out.print("Enter Operator(+,-,*,/,%):");
        op=sc.next().charAt(0);

        if(op=='+'){
            System.out.println(a+b);
        }
        else if(op=='-'){
            System.out.println(a-b);
        }
        else if(op=='*'){
            System.out.println(a*b);
        }
        else if(op=='/'){
            System.out.println(a/b);
        }
        else
        {
            System.out.println("Can not divide by Zero");
        }
        sc.close();

    }
    
}
