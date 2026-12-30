
import java.util.Scanner;
public class NestedIfDemo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int age;
        boolean hasID;

        System.out.print("Enter Age");
        age=sc.nextInt();
        System.out.print("Do you have ID?(true/false)");
        hasID=sc.nextBoolean();

        if(age>=18){
            if(hasID){
                System.out.println("Entry allow");
            }else{
                System.out.println("Please not allowed");
            }
        }else{
            System.out.println("Entru not allow");
        }
        sc.close();

            }
        }
