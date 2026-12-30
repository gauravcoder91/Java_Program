
import java.util.Scanner;
public class CountDigits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        int count=0;
        System.out.print("Enter number");
        n=sc.nextInt();

        do { 
            n/=10;
            count++;
        }
        while(n!=0);
        System.out.println("Digits="+count);
    }
    
}
