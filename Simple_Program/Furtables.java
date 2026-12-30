
import java.util.Scanner;
public class Furtables {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int n,t;
        System.out.print("Enter number");
        n=sc.nextInt();

        for(int i=1;i<=10;i++){
            t=n*i;
            System.out.println(n+"x"+i+"="+t);
        }
        sc.close();

    }
    
}
