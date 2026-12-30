
import java.util.Scanner;
public class ArmStrong {
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);

        int n,original,temp,digit;
        int count=0,sum=0,power;

        System.out.print("Enter a number");
        n=sc.nextInt();

        original=n;
        temp=n;
        do{
            count++;
            temp=temp/10;
        }
        while(temp>0);

        temp=n;
        while(temp>0){
            digit=temp%10;
            power=1;
        }
        for(int i=1;i<=count;i++){
            power=power*digit;
        }
        sum=sum+power;
        temp=temp/10;
    }
    if(sum==original){
        System.out.println("Armstrong number");
    } else{
        System.out.println("Armstrong not a number");
    }
    sc.close();
}

