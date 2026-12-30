
import java.util.Scanner;
public class Average {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int a,b,c;
        double avg;

        System.out.print("Enter a number");
        a=sc.nextInt();
        System.out.print("Enter b number");
        b=sc.nextInt();
        System.out.print("Enter c number");
        c=sc.nextInt();

        avg=a+b+c/3;
        System.out.println("Average="+avg);
        sc.close();
    }
}


