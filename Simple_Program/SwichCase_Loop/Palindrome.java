import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n,original,rev=0,digit;
        System.out.print("Enter a number");
        n=sc.nextInt();
        original=n;
        while(n>0){
            digit=n%10;
            rev=rev*10+digit;
            n=n/10;
        }
        if(original==rev){
            System.out.println("Palidrome");
        }else{
            System.out.println("not palidrome");
        
        }
        sc.close();

    }
    
}
