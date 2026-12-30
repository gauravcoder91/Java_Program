
import java.util.Scanner;

public class WhileTables {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n,t;
        System.out.print("Enter number");
        n=sc.nextInt();
        int i=1;
        while(i<=10){
            t=n*i;
            System.out.println(n+"x"+i+"="+t);
            i++;
        }

            sc.close();
        }
    }
