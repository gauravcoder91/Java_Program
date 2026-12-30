package Array;

import java.util.Scanner;
public class Multi{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int[][]a=new int[3][3];
        int[][]b=new int[3][3];
        int[][]c=new int[3][3];

        System.out.println("Matrix A");
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length;j++){
            a[i][j]=sc.nextInt();
        }
    }
    for(int i=0;i<a.length;i++){
        for(int j=0;j<a.length;i++){
            System.out.print(a[i][j]+" ");
        }
        System.out.println();
    }

         System.out.println("Matrix B");
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length;j++){
            b[i][j]=sc.nextInt();
        }
    }
    for(int i=0;i<a.length;i++){
        for(int j=0;j<a.length;i++){
            System.out.print(b[i][j]+" ");
        }
        System.out.println();
    }

          // Sum of Two Matrix
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                c[i][j] = a[i][j] * b[i][j];
            }
        }

        // Display Result
        System.out.println("Sum of Two Matrix:");

        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();


    }
    
}
