import java.util.Scanner;
public class Marksheet {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int m1,m2,m3,m4,m5,total;
        double percentage;

        System.out.print("Enter marks in English");
        m1=sc.nextInt();
        System.out.print("Enter marks in Math");
        m2=sc.nextInt();
        System.out.print("Enter marks in Science");
        m3=sc.nextInt();
        System.out.print("Enter marks in computer");
        m4=sc.nextInt();
        System.out.print("ENter marks in hindi");
        m5=sc.nextInt();

        total=m1+m2+m3+m4+m5;
        percentage=total/5.0;

        System.out.println("Total Marks="+total);
        System.out.println("Percentage="+percentage+"%");

        if(m1>=33&&m2>=33&&m3>=33&&m4>=33&&m5>=33){
            System.out.println("Result:Pass");
        } else{
            System.out.println("Result:Fail");
        }
        sc.close();
    }
}

