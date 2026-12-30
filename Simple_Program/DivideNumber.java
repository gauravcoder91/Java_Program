import java.util.Scanner;
public class DivideNumber {
 public static void main(String[] args){
    Scanner sc=new Scanner(System.in);

    double a,b,c;
    System.out.print("Enter number a");
    a=sc.nextDouble();
    System.out.print("Enter number b");
    b=sc.nextDouble();

    c=a/b;
    System.out.println(c);
    sc.close();
 }   
}
