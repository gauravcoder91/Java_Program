
import java.util.Scanner;
public class SwapWithoutThird {

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int a,b;
        System.out.print("Enter A");
        a=sc.nextInt();
        System.out.print("Enter B");
        b=sc.nextInt();

        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("a="+a+",b="+b);
        sc.close();
    }
    
}
