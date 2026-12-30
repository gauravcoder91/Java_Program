

import java.util.Scanner;
public class  Nested1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int ID,password;

        System.out.print("Enter Id");
        ID=sc.nextInt();
        System.out.print("Password");
        password=sc.nextInt();

        if(ID==1234){
            if(password==5678){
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
