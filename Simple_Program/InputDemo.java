
import java.util.Scanner;
public class InputDemo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;

        System.out.print("Enter a numbe");
        a=sc.nextInt();

        System.out.println("You entered"+a);
        sc.close();

    }
    
}
