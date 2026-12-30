
import java.util.Scanner;
public class SimpleCalculator {
    public void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=10,b=20;
        char op;
        System.out.print("Enter Operator(+,-,*,/)");
        op=sc.next().charAt(0);

        switch(op){
            case '+': 
            System.out.println(a+b);
            break;
            case '-':
            System.out.println(a-b);
            break;
            case '*':
            System.out.println(a*b);
            break;
            case '/':
            if(b!=0){
            System.out.println(a/b);
            }
            break;
            default:
            System.out.println("Invailed Operator");
        }
    }
}
