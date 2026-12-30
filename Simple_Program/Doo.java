    

import java.util.Scanner;

public class Doo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n,t;
        System.out.print("Enter number");
        n=sc.nextInt();
        int i=1;
        do{
            t=n*i;
            System.out.println(n+"x"+i+"="+t);
            i++;
        }
        while(i<=10);
        sc.close();
    }
}
