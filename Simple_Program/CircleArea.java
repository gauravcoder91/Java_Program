
import java.util.Scanner;
public class CircleArea{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        double r,pi=3.14, Area;


        System.out.print("Enter Radius");
        r=sc.nextDouble();
        Area=pi*r*r;

        System.out.println(Area);
        sc.close();
    }
    
}
