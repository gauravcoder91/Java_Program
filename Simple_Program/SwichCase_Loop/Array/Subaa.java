package Array;
import java.util.Scanner;
public class Subaa{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[]a=new int[5];
        int[]b=new int[5];
        int sub=0;

        for(int i=0;i<a.length;i++){
            System.out.println("Enter a numbrer");
            a[i]=sc.nextInt();
        
        }
        
        for(int i=0;i<a.length;i++){
            System.out.println("Enter a numbrer");
            b[i]=sc.nextInt();
        
        }

        for(int i=0;i<a.length;i++){
            sub=a[i]+b[i];
        }
        System.out.println("sub="+sub);
        sc.close();
    }
}
