import java.util.Scanner;

public class RectangleArea {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int l,w,Area;
        System.out.print("Enter Length");
        l=sc.nextInt();
        System.out.print("Enter Width");
        w=sc.nextInt();

        Area=l*w;
        System.out.println(Area);
        sc.close();

    }
    
}
